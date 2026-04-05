package com.hibernate.main;
import com.hibernate.model.User; 
import com.hibernate.utils.HibernateUtils;
import java.util.List;

import org.hibernate.Transaction;
import org.hibernate.Session;


import java.time.LocalDateTime;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class HibernateMain{
	public static void main(String args[]) {
		createDatabase();
		User user = new User();
		user.setUsername("Hello");
		user.setEmail("A@gmail.com");
		user.setPassword("Hpppape12311");
		user.setCreatedat(LocalDateTime.now());
		user.setUpdatedat(LocalDateTime.now());
		Session session = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = null;
		try {
//			Inserting the data 
			tx = session.beginTransaction();
			System.out.println("transaction begin");
			session.persist(user);
			session.flush();
			System.out.println("data insert");
			tx.commit();
			System.out.println("Data inserted successfully");
		}catch(Exception e) {
			if(tx != null) {
				tx.rollback();
				System.out.println("Rollback occurs"+e);
			}
		}finally {
			session.close();
		}
		
		session = HibernateUtils.getSessionFactory().openSession();
		
//		READING THE DATA
		try {
			List<User>data = session.createQuery("from User",User.class).getResultList();
			for(User obj : data) {
				System.out.println("ID : "+obj.getUid());
				System.out.println("Name : "+obj.getUsername());
				System.out.println("Email : "+obj.getEmail());
				System.out.println("Password : "+obj.getPassword());
				System.out.println("Create Date : "+obj.getCreatedat());
				System.out.println("Update Date : "+obj.getUpdatedat());
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
//		SPECIFIC DATA
		try {
			User obj = session.get(User.class,user.getUid());
			System.out.println("Id : "+obj.getUid());
			System.out.println("Name : "+obj.getUsername());
		}catch(Exception e) {
			System.out.println("Exception : "+e);
		}
		
//		Update DATA 
		try {
			tx = session.beginTransaction();
			User userObj = session.get(User.class,user.getUid());
			userObj.setUsername("RajaHindustani");
			session.merge(userObj);
			tx.commit();
		}catch(Exception e) {
			System.out.println("Exception : "+e);
		}
	
// Delete Data
	try {
		tx = session.beginTransaction();
		User userObj = session.get(User.class, user.getUid());
		session.remove(userObj);
		tx.commit();
		System.out.println("Data deleted successfully");
	}catch(Exception e) {
		System.out.println("Exception : "+e);
	}
	}
	public static void createDatabase() {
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

