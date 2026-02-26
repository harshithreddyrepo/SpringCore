package com.telusko.services;

public class FedEx implements DeliveryService {  // Dependent class

	static {
		System.out.println("FedEx class loaded");
	}

	public FedEx() {
		System.out.println("FedEx bean is created");
	}
	
	@Override
	public Boolean deliverTheProduct(Double amount) {
		// TODO Auto-generated method stub
		System.out.println("Product Delivered through FedEx, amount paid:"+amount);
		return true;
	}

}
