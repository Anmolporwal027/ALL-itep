package com.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan("com.spring.controller")
public class AppConfig{
	
	@Bean
	public InternalResourceViewResolver internalViewResolver() {
		InternalResourceViewResolver ivrs = new InternalResourceViewResolver();
		ivrs.setPrefix("/WEB-INF/views/");
		ivrs.setSuffix(".jsp");
		
		return ivrs;
	}
}