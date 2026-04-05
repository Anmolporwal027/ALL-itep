package com.spring.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan("com.spring.controller")
@EnableWebMvc
@PropertySource("classpath:application.properties")
public class AppConfig implements WebMvcConfigurer {
	@Value("${upload.filepath}")
	String filepath;
	
	@Bean
	public InternalResourceViewResolver internalViewResolver() {
		InternalResourceViewResolver ivr = new InternalResourceViewResolver();
		ivr.setPrefix("/WEB-INF/views/");
		ivr.setSuffix(".jsp");
		return ivr; 
	}
	
	@Override 
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry  
			.addResourceHandler("/css/**")
			.addResourceLocations("/css/");
		registry
			.addResourceHandler("/images/**")
			.addResourceLocations("/images/");   
		registry
	  		.addResourceHandler("/js/**")
			.addResourceLocations("/js/");
		registry
			.addResourceHandler("/uploads/**")
			.addResourceLocations("file:///"+filepath);
	}
	
	@Bean
	public StandardServletMultipartResolver multipartResolver() {
		return new StandardServletMultipartResolver();
	}
}
