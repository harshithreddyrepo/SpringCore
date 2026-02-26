package com.telusko.main;

import com.telusko.services.DeliveryService;

public class Amazon {  //Target class
	
	static {
		System.out.println("Amazon class loaded");
	}

	private DeliveryService service;

	public Amazon() {
		System.out.println("Amazon bean is created");
	}

	public Amazon(DeliveryService service) {
		super();
		this.service = service;
	    System.out.println("Constructor injection performed");
	}

	public void setService(DeliveryService service) {
		this.service = service;
		System.out.println("Setter injection performed");
	}
	
	public Boolean deliverProduct(Double amount) {
		service.deliverTheProduct(amount);
		return true;
	}
	
	
}
