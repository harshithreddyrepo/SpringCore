package com.telusko.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.telusko.services.FedEx;

public class LaunchApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext container = new ClassPathXmlApplicationContext("applicationConfigure.xml");

		Amazon fedEx = container.getBean(Amazon.class);

 		Boolean delivered = fedEx.deliverProduct(445.5);

		if (delivered) {
			System.out.println("Product successfully delivered");
		} else {
			System.out.println("Product not delivered");
		}

	}
}
