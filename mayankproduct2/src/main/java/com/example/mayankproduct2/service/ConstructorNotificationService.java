package com.example.mayankproduct2.service;

import org.springframework.stereotype.Service;

@Service
public class ConstructorNotificationService {

	private final EmailService emailService;

	public ConstructorNotificationService(EmailService emailService) {
		this.emailService = emailService;
	}

	public String sendEmail(String msg) {
		return "Constructor Injection -> " + emailService.sendEmail(msg);
	}
}