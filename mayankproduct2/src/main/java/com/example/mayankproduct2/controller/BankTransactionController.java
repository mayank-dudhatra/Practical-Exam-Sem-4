package com.example.mayankproduct2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@RestController
public class BankTransactionController {

	private static final String JDBC_URL = "jdbc:mysql://localhost:3306/lenden2";
	private static final String JDBC_USER = "root";
	private static final String JDBC_PASSWORD = "";
	private static final int TARGET_ACCOUNT_NUMBER = 102;

	@GetMapping("/transaction")
	public String processTransaction(@RequestParam int accountNumber, @RequestParam double amount) {
		try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)) {
			connection.setAutoCommit(false);

			try {
				if (!hasEnoughBalance(connection, accountNumber, amount)) {
					connection.rollback();
					return "Transaction Failed - Insufficient Balance";
				}

				int debitCount = updateBalance(connection, accountNumber, -amount);
				int creditCount = updateBalance(connection, TARGET_ACCOUNT_NUMBER, amount);

				if (debitCount == 0 || creditCount == 0) {
					throw new SQLException("Account update failed");
				}

				connection.commit();
				return "Transaction Successful - Debited " + amount + " from Account " + accountNumber
						+ " and Credited to Account " + TARGET_ACCOUNT_NUMBER;
			} catch (Exception exception) {
				connection.rollback();
				return "Transaction Failed - " + exception.getMessage();
			}
		} catch (SQLException exception) {
			return "Transaction Failed - Database Error: " + exception.getMessage();
		}
	}

	private boolean hasEnoughBalance(Connection connection, int accountNumber, double amount) throws SQLException {
		String selectSql = "SELECT balance FROM accounts WHERE account_number = ? FOR UPDATE";
		try (PreparedStatement preparedStatement = connection.prepareStatement(selectSql)) {
			preparedStatement.setInt(1, accountNumber);
			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				if (!resultSet.next()) {
					return false;
				}
				return resultSet.getDouble("balance") >= amount;
			}
		}
	}

	private int updateBalance(Connection connection, int accountNumber, double amount) throws SQLException {
		String updateSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
		try (PreparedStatement preparedStatement = connection.prepareStatement(updateSql)) {
			preparedStatement.setDouble(1, amount);
			preparedStatement.setInt(2, accountNumber);
			return preparedStatement.executeUpdate();
		}
	}
}
