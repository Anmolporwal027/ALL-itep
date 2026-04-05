package com.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.spring")
public class AppConfig{
	@Bean
	public EmailService getEmailService() {
		return new EmailService();
	}
	
	@Bean
	public HelloService getHelloService() {
		return new HelloService("Hello for user From Hello Service");
	}
} 