package main;

import java.util.ArrayList;
import java.util.List;

import entity.Userql;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

public class JpaMain3{
	public static void main(String args[]) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mypunit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		
		try {
//			NAMED QUERY WITH ANNOTATION
			/*
			TypedQuery<Userql> query = em.createNamedQuery("Userql.findByEmail", Userql.class);
		 	query.setParameter("email", "andrew@gmail.com");
		 	
		 	Userql user = query.getSingleResult();
			System.out.println("UserId: "+user.getUid());
			System.out.println("Username : "+user.getUsername());
			System.out.println("Email : "+user.getEmail());
			System.out.println("Password : "+user.getPassword());
			System.out.println("Address : "+user.getAddress());
			System.out.println("Salary : "+user.getSalary());
			*/
			
//			NATIVE QUERY WITHOUT ANNOTATION
			/*
			String query = "select * from Userql where email = ?";
			Query q = em.createNativeQuery(query,Userql.class);
			q.setParameter(1,"Raj@gmail.com");
			
			Userql user = (Userql)q.getSingleResult();
			System.out.println("UserId: "+user.getUid());
			System.out.println("Username : "+user.getUsername());
			System.out.println("Email : "+user.getEmail());
			System.out.println("Password : "+user.getPassword());
			System.out.println("Address : "+user.getAddress());
			System.out.println("Salary : "+user.getSalary());
			*/
			
//			NATIVE NAMED QUERY
			TypedQuery<Userql> q = em.createNamedQuery("Userql.findByUsername",Userql.class);
			q.setParameter(1,"Raj@gmail.com");
			Userql user = q.getSingleResult();
			System.out.println("UserId: "+user.getUid());
			System.out.println("Username : "+user.getUsername());
			System.out.println("Email : "+user.getEmail());
			System.out.println("Password : "+user.getPassword());
			System.out.println("Address : "+user.getAddress());
			System.out.println("Salary : "+user.getSalary());
			
			
			tx.commit();
		}catch(Exception e) {
			if(tx != null)
				tx.rollback();
				System.out.println(" Rollback takes place ");
		}
		em.close();
		emf.close();
	}
}