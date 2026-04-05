 package com.hibernate.utils;
 
 import com.hibernate.model.User;
 import org.hibernate.SessionFactory; 
 import org.hibernate.cfg.Configuration;
 
 public class HibernateUtils{
	 public static SessionFactory getSessionFactory(){
		 SessionFactory sessionFactory  = null;
		 try {
			 Configuration configuration = new Configuration();
			 configuration.addAnnotatedClass(User.class);
			 sessionFactory = configuration.configure("hibernate.cfg.xml").buildSessionFactory();
		 }catch(Exception e) {
			 System.out.println("Exception : "+e);
		 }
		 return sessionFactory;
	 }
 }
 