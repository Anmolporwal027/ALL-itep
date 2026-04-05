package com.spring.mainApp;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.config.AppConfig;
import com.spring.service.Service;

public class MainApplication{
	public static void main(String args[]) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		Service user = context.getBean(Service.class);
		user.displayMessage();
		user.showMessage();
		System.out.println(user.printMessage()); 
		try { 
			user.drawUserService();
		}catch(Exception e) {
			System.out.println(e);
		}
	}
}