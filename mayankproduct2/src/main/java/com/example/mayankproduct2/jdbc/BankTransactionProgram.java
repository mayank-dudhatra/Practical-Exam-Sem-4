package com.example.mayankproduct2.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BankTransactionProgram {

	private static final String JDBC_URL = "jdbc:mysql://localhost:3306/lenden2";
	private static final String JDBC_USER = "root";
	private static final String JDBC_PASSWORD = "";
	private static final int TARGET_ACCOUNT_NUMBER = 102;

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter account number: ");
		int accountNumber = scanner.nextInt();
		System.out.print("Enter amount: ");
		double amount = scanner.nextDouble();

		try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)) {
			connection.setAutoCommit(false);

			try {
				if (!hasEnoughBalance(connection, accountNumber, amount)) {
					connection.rollback();
					System.out.println("Transaction Failed");
					return;
				}

				int debitCount = updateBalance(connection, accountNumber, -amount);
				int creditCount = updateBalance(connection, TARGET_ACCOUNT_NUMBER, amount);

				if (debitCount == 0 || creditCount == 0) {
					throw new SQLException("Account update failed");
				}

				connection.commit();
				System.out.println("Transaction Successful");
			} catch (Exception exception) {
				connection.rollback();
				System.out.println("Transaction Failed");
			}
		} catch (SQLException exception) {
			System.out.println("Transaction Failed");
		}
	}

	private static boolean hasEnoughBalance(Connection connection, int accountNumber, double amount) throws SQLException {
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

	private static int updateBalance(Connection connection, int accountNumber, double amount) throws SQLException {
		String updateSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
		try (PreparedStatement preparedStatement = connection.prepareStatement(updateSql)) {
			preparedStatement.setDouble(1, amount);
			preparedStatement.setInt(2, accountNumber);
			return preparedStatement.executeUpdate();
		}
	}
}