package com.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService{
	private EmailService emailService;
	private HelloService helloService;
	
	@Autowired
	private SmsService smsService;
	
	public UserService() {
		System.out.println("User Service Message automated");
	}
	
	//Constructor injection
	@Autowired // if you have more than one constructor, then you needs to write @AutoWired annotation here
	public UserService(EmailService emailService) {
		this.emailService = emailService;
	}
	
	//setter injection
	@Autowired
	public void setHelloMessage(HelloService helloService) {
		this.helloService = helloService;
	}
	
	public void getAllData() {
		emailService.setEmailMessage("Email for uSer from emailService");
		System.out.println(emailService.getEmailMessage());
		System.out.println(helloService.getHelloMessage());
		smsService.printSms();
	}
	
}