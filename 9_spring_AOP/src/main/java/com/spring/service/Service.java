package com.spring.service;

import org.springframework.stereotype.Component;

@Component
public class Service{
	public void displayMessage() {
		System.out.println("Display Message of Main Object");
	}
	

	public void showMessage() {
		System.out.println("show Message of Main Object");
	}

	public void drawUserService() {
//		System.out.println("drawUserService method invoked");
		throw new RuntimeException("Drew User Exception ");
	}
	
	public String printMessage() {
		return "Printing message ";
	}
}