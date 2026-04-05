package com.spring;

public class HelloService{
	public String helloMessage;

	public HelloService(String helloMessage) {
		this.helloMessage = helloMessage;
	}

	public String getHelloMessage() {
		return helloMessage;
	}
	
}