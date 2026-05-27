package com.practice.demospring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="com.practice")
public class AppConfig {
	@Bean("User1")
	public User getUser1() {
		return new User(3,"Prakash");
		
	}
	@Bean("User2")
	public User getUser2() {
		return new User(4,"Ashish");
	}

}
