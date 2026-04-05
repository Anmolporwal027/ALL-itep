package main;

import entity.User; 
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class JPAMain{
	public static void main(String args[]) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mypunit");
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		
		User obj = new User();
		obj.setName("zederw");
		obj.setEmail("zendrew@gmail.com");
		obj.setPassword("zendrew@123");
		
//		INSERT
		try {
			em.persist(obj);
			tx.commit();
		}catch(Exception e) {
			tx.rollback();
		}
		
//		READ and UPDATE  
		tx = em.getTransaction();
		tx.begin();
		try {
			User u = em.find(User.class, obj.getUid());
			
			System.out.println(u.getName());
			System.out.println(u.getEmail());
			System.out.println(u.getPassword());
			System.out.println(u.getUid());
			
			u.setName("suku");
			u.setEmail("suku@gmail.com");
			u.setPassword("suku12121");
			
			em.merge(u);
			tx.commit();
		}catch(Exception e) {
			tx.rollback();
		}		
		
// 		DELETE
		tx = em.getTransaction();
		tx.begin();
		try {
//			User u1 = em.find(User.class, 4); //for specific row deletion
			User u1 = em.find(User.class, obj.getUid());
			em.remove(u1);
			tx.commit();
			System.out.println("Deletion Done Successfully");
		}catch(Exception e) {
			tx.rollback();
		}
	}
}