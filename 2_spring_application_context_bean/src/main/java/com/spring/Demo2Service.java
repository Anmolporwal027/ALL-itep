package com.spring;
import org.springframework.stereotype.Component;

@Component
//This tells Spring: “Hey, this is a bean. I want you to manage it.”
public class Demo2Service{
	public void getMessage(){
		System.out.println("Demo2 Service class object using Componenet Bean");
	}
}