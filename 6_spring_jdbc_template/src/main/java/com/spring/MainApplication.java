package com.spring;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.config.AppConfig;
import com.spring.dao.UserDao;
import com.spring.model.User;

public class MainApplication{
	public static void main(String args[]) {		
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		UserDao userDao = context.getBean(UserDao.class);
		
		userDao.addUser(new User(1,"Anmol","ANmol@gmail.com","Suwasra"));
		userDao.addUser(new User(2,"Vaibhav","vaibhav@gmail.com","Suwaa"));
		userDao.addUser(new User(3,"Pranjal","Pranjal@gmail.com","Susra"));
		userDao.addUser(new User(4,"Kusi","Khushi@gmail.com","Ssra"));
		System.out.println("User Added Successfully");
		
		userDao.updateUser(new User(2,"VaibhavUpdated","vaibhav@gmail.com","Suwaa"));
		System.out.println("User Updated successfully");
		
		userDao.deleteUser(3);
		System.out.println("User deleted successfuflly");
		
		List<User>list = userDao.getAllUser();
		for(User u : list) {
			System.out.println(u);
		}
	}
}