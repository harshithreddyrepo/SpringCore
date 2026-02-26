package com.telusko.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Configure {

	public  Configure() {
		System.out.println("Configuration bean is created");
	}
	
	@Bean
	public Beta betaInstance() {
		Beta beta = new Beta();
		return beta;
	}
}
