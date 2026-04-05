package com.spring;

import org.springframework.context.annotation.Bean; 
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
//tells Spring this class contains bean definitions / configuration.
@ComponentScan("com.spring")
//tells Spring: “Scan this package for any @Component classes.”
public class AppConfig{
	
	@Bean
//	When someone asks for a bean of type Demo1Service (or the name demo1Service), call this method and register the returned object in the container.
	public Demo1Service demo1Service() {
		return new Demo1Service();
	}
}