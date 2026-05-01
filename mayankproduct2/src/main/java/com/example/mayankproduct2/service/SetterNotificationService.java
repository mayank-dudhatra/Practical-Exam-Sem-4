package com.example.mayankproduct2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SetterNotificationService {

	private EmailService emailService;

	@Autowired
	public void setEmailService(EmailService emailService) {
		this.emailService = emailService;
	}

	public String sendEmail(String msg) {
		return "Setter Injection -> " + emailService.sendEmail(msg);
	}
}