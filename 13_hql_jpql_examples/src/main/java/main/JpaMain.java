package main;

import entity.Userql;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class JpaMain{
	public static void main(String args[]) {
//		Userql user = new Userql();
//		user.setUsername("andy");
//		user.setEmail("andy1@gmail.com");
//		user.setPassword("andy1@1241");
//		user.setAddress("andypur, Madhya Pradesh");
//		user.setSalary(90000);
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mypunit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		
		try {
			
			tx.begin();
			Userql u = em.find(Userql.class, 1);
			System.out.println("Username fist session : "+u.getUsername());
			tx.commit();
		}catch(Exception e) {
			tx.rollback();
			System.out.println("roll back takes place");
		}
		em.close();
		
		em = emf.createEntityManager();
		tx = em.getTransaction();
		
		try {
			tx = em.getTransaction();
			tx.begin();
			Userql u = em.find(Userql.class, 1);
			System.out.println("Username second session : "+u.getUsername());
			tx.commit();
		}catch(Exception e) {
			tx.rollback();
			System.out.println("roll back takes place");
		}
		em.close();
		emf.close();
		
		
	}
}