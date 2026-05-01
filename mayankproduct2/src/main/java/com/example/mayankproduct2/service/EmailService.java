package com.example.mayankproduct2.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

	public String sendEmail(String msg) {
		String response = "EmailService sent: " + msg;
		System.out.println(response);
		return response;
	}
}