package com.spring;

import org.springframework.stereotype.Component;

@Component
public class SmsService{
	public String SmsService;

	public void printSms() {
		System.out.println("Sms for user from sms service");
	}
	
}