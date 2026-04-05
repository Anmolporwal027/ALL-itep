package com.hibernate.main;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.model.User;
import com.hibernate.utils.HibernateUtils;

public class HibernateMain{
	public static void main(String args[]) {
		createDatabaseIFNotExist();
		User user = new User();
		user.setUsername("Anmol");
		user.setEmail("anmol@gmail.com");
		user.setPassword("anmol@123");
		 user.setAddress("Indore");
		
		Session session = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx= session.beginTransaction();
			session.persist(user);
			tx.commit();
		}
		catch(Exception e) {
			if(tx != null) {
				System.out.println("Transaction roll back occurs");
				tx.rollback();
			}
		}
	}
	
	public static void createDatabaseIFNotExist() {
		String DRIVER = "com.mysql.cj.jdbc.Driver";
		String URL = "jdbc:mysql://localhost:3306/";
		String USER = "root";
		String PASS = "root";
		String DATABASE = "BasicHibernate";
		try {
			Class.forName(DRIVER);
			Connection con = DriverManager.getConnection(URL,USER,PASS);
			Statement st = con.createStatement();
			String QUERY = "CREATE DATABASE IF NOT EXISTS "+DATABASE;
			st.execute(QUERY);
		}catch(ClassNotFoundException | SQLException e) {
			System.out.println("Exception "+e);
		}
		
	}
}
