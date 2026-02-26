package com.telusko.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
public class GreetMe {

	@Autowired
	private LocalDateTime dependent;
	
	public GreetMe() {
		System.out.println("GreetMe bean is created");
	}
	
	
//	@Bean
//	public LocalDateTime getInstance() {
//		System.out.println("LocalDateTime object created manually");
//		return LocalDateTime.now();
//	}
	
	
	public void greetMe() {
		int time=dependent.getHour();
		if(time<12)
			System.out.println("Good Morning!");
		else if(time<16)
			System.out.println("Good Afternoon!");
		else if(time<20)
			System.out.println("Good Evening");
		else
			System.out.println("Good Night");
	}
}
