package com.telusko.configuration;



import java.time.LocalDateTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages={"com.telusko"})
public class Config {

	public Config() {
		System.out.println("Config bean is created");
	}
	
	@Bean
	public LocalDateTime getInstance() {
		System.out.println("LocalDateTime object created manually");
		return LocalDateTime.now();
	}
}
