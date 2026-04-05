package com.spring;

import org.springframework.beans.factory.annotation.Autowired;

public class UserService{
	HelloService hello;
	EmailService email;
	
	@Autowired
	SmsService sms;
	
//	Dependency injection through Constructor injection
	UserService(HelloService hello){
		this.hello = hello;
	}
	
	
// Dependency injection through Setter injection
	public void setEmail(EmailService email) {
		this.email = email;
	}
	
	public void getAll() {
		System.out.println(hello.getHelloMessage());
		System.out.println(email.getEmail());
		sms.getSMS();
	}
	
}