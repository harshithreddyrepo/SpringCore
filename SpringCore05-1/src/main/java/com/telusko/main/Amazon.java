package com.telusko.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.telusko.services.DeliveryService;

public class Amazon {  //Target class
	
	static {
		System.out.println("Amazon class loaded");
	}

	@Autowired  // Field injection
	@Qualifier("fedEx")
	private DeliveryService service;

	public Amazon() {
		System.out.println("Amazon bean is created");
	}

	@Autowired  // Constructor Injection
	// @Qualifier("blueDart") Error: Qualifier cannot be used on constructor directly
	public Amazon(@Qualifier("blueDart")DeliveryService service) {
		super();
		this.service = service;
		System.out.println("Constructor injection performed");
	}

	//@Autowired  // Setter Injection
	public void setService(DeliveryService service) {
		this.service = service;
		System.out.println("Setter injection performed");
	}
	
	public Boolean deliverProduct(Double amount) {
		service.deliverTheProduct(amount);
		return true;
	}
	
	
}
