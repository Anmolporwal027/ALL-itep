package com.hibernate.main;

import com.hibernate.model.User; 
import com.hibernate.utils.HibernateUtils;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;

public class HibernateMain{
	public static void main(String args[]){
		createDatabaseIfNotExists();
		User user = new User();
		user.setUsername("bnmol");
		user.setEmail("Anmol@gmail.com");
		user.setPassword("Anmol@123132");
		user.setCreatedat(LocalDateTime.now());
		user.setUpdatedat(LocalDateTime.now());
		
		Transaction tx = null;
		Session session = HibernateUtils.getSessionFactory().openSession();
		try {
			tx = session.beginTransaction();
			session.persist(user);
			session.flush();
			tx.commit();
		}catch(Exception e) {
			tx.rollback();
		}
		
		try {
			tx = session.beginTransaction();
			User obj = session.get(User.class, user.getUid());
			obj.setUsername("bunit");
			session.merge(obj);
			tx.commit();
			System.out.println("Session Updated successfully");
		}catch(Exception e) {
			System.out.println("Exception "+e);
		}
	}
	
	public static void createDatabaseIfNotExists() {
		String DRIVER = "com.mysql.cj.jdbc.Driver";
		String URL = "jdbc:mysql://localhost:3306/";
		String USER = "root";
		String PASS = "root";
		String DATABASE = "BasicHibernate";
		
		try {
			String Query = "Create Database if not exists "+DATABASE;
			Class.forName(DRIVER);
			Connection con = DriverManager.getConnection(URL,USER,PASS);
			Statement st = con.createStatement();
			st.execute(Query);
			
		}catch(ClassNotFoundException | SQLException e) {
			System.out.println("Exception "+e);
		}
		
	}
}