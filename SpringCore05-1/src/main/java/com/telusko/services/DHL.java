package com.telusko.services;

public class DHL implements DeliveryService { // Dependent class

	static {
		System.out.println("DHL class loaded");
	}

	public DHL() {
		System.out.println("DHL bean is created");
	}
	
	@Override
	public Boolean deliverTheProduct(Double amount) {
		// TODO Auto-generated method stub
		System.out.println("Product Delivered through DHL, amount paid:"+amount);
		return true;
	}

}
