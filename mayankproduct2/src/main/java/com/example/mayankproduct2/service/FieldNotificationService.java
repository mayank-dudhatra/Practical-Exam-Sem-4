package com.example.mayankproduct2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FieldNotificationService {

	@Autowired
	private EmailService emailService;

	public String sendEmail(String msg) {
		return "Field Injection -> " + emailService.sendEmail(msg);
	}
}