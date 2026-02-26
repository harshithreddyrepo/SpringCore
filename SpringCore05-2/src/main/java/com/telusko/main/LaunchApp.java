package com.telusko.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.telusko.configuration.Config;
import com.telusko.services.GreetMe;

public class LaunchApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext container = new AnnotationConfigApplicationContext(Config.class);
		GreetMe bean = container.getBean(GreetMe.class);
		bean.greetMe();
		
	}

}
