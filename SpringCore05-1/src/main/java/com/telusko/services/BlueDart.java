package com.telusko.services;

public class BlueDart implements DeliveryService {  // Dependent class

	static {
		System.out.println("BlueDart class loaded");
	}

	public BlueDart() {
		System.out.println("BlueDart bean is created");
	}
	
	@Override
	public Boolean deliverTheProduct(Double amount) {
		// TODO Auto-generated method stub
		System.out.println("Product Delivered through BlueDart, amount paid:"+amount);
		return true;
	}

}
