package com.example.mayankproduct2.controller;

import com.example.mayankproduct2.service.ConstructorNotificationService;
import com.example.mayankproduct2.service.FieldNotificationService;
import com.example.mayankproduct2.service.SetterNotificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

	private final FieldNotificationService fieldNotificationService;
	private final ConstructorNotificationService constructorNotificationService;
	private final SetterNotificationService setterNotificationService;

	public NotificationController(FieldNotificationService fieldNotificationService,
			ConstructorNotificationService constructorNotificationService,
			SetterNotificationService setterNotificationService) {
		this.fieldNotificationService = fieldNotificationService;
		this.constructorNotificationService = constructorNotificationService;
		this.setterNotificationService = setterNotificationService;
	}

	@GetMapping("/notify/field")
	public String notifyWithFieldInjection() {
		return fieldNotificationService.sendEmail("Test");
	}

	@GetMapping("/notify/constructor")
	public String notifyWithConstructorInjection() {
		return constructorNotificationService.sendEmail("Test");
	}

	@GetMapping("/notify/setter")
	public String notifyWithSetterInjection() {
		return setterNotificationService.sendEmail("Test");
	}
}