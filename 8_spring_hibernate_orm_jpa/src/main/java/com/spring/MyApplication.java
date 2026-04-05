package com.spring;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.config.AppConfig;
import com.spring.model.User;
import com.spring.service.UserService;

public class MyApplication{
	public static void main(String args[]) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		UserService user = context.getBean(UserService.class);
		
	try {
		User u1 = new User();
		u1.setUsername("Andrew");
		u1.setEmail("a@gmail.com");
		u1.setAddress("andore");
		
		User u2 = new User();
		u2.setUsername("bndrew");
		u2.setEmail("b@gmail.com");
		u2.setAddress("bndore");

		
		User u3 = new User();
		u3.setUsername("cndrew");
		u3.setEmail("c@gmail.com");
		u3.setAddress("cndore");

		
		User u4 = new User();
		u4.setUsername("dndrew");
		u4.setEmail("d@gmail.com");
		u4.setAddress("dndore");

		user.addUserService(u1);
		user.addUserService(u2);
		user.addUserService(u3);
		user.addUserService(u4);
		
		user.deleteUserService(3);
		
		User ud = user.getUserByIdService(1);
		ud.setUsername("AAndru");
		ud.setAddress("sindoree");
		user.updateUserService(ud);
		
		System.out.println("User Updated : "+user.getUserByIdService(1));
		
		List<User>u  = user.getAllUserService();
//		for(User us : u) {
			System.out.println(u);
//		}
	}catch(Exception e) {
		System.out.println("Exception : "+e);
	}
		
	}
} 