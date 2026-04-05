package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//Dependency Injection means Spring creates objects and injects their dependencies instead of the programmer doing it manually.
public class MainApplication{
	public static void main(String args[]) {
		ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
		UserService user = context.getBean(UserService.class);
		
		user.getAll();
	}
}