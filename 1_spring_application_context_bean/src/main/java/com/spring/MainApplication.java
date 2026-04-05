package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class MainApplication{
	public static void main(String args[]) {
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean.xml");
//		“When the application starts, Spring loads the XML file, converts bean definitions into metadata,
//		creates the objects using IoC, injects dependencies through setters or constructors, manages their
//		life cycle in the container, and returns the ready object whenever getBean() is called.”
		Demo1Service demo1 = (Demo1Service)applicationContext.getBean("demo1Service");
		System.out.println(demo1.getMessage());
		
		Demo2Service demo2 = applicationContext.getBean(Demo2Service.class);
		demo2.getMessage();
	}
}