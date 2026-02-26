package com.telusko.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.telusko.configuration.Beta;

public class LaunchApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext container = new ClassPathXmlApplicationContext("applicationConfig.xml");
		
		Beta bean = container.getBean(Beta.class);
		
		bean.display();
		
	}

}
