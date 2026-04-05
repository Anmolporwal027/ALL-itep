package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MyApplication{
	public static void main(String args[]) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//		Spring scanned the package (because of @ComponentScan) and found Demo2Service.
		
		Demo1Service obj1 = context.getBean(Demo1Service.class);	//Spring looks in the container and finds the Demo1Service bean created via your @Bean method.
		obj1.setMessage("Demo1Servive used and created using Bean annotation ");
		System.out.println(obj1.getMessage());
		obj1.printMessage();
		
		Demo2Service obj2 = context.getBean(Demo2Service.class);
		obj2.getMessage();
	}
}