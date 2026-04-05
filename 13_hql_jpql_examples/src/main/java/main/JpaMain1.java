package main;
import java.util.List; 

import entity.Userql;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

public class JpaMain1{
	public static void main(String args[]) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mypunit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		
		try {
//			UPDATING IN THE TABLE
			
//			String query = "update Userql set username=:username, password=:password, address=:address, salary=:salary where email=:email";
//			Query q = em.createQuery(query);
//			q.setParameter("username", "Andy");
//		 	q.setParameter("password", "12345678");
//		 	q.setParameter("address", "Indore Madhya Pradesh");
//		 	q.setParameter("salary", 95000);
//		 	q.setParameter("email", "Raj@gmail.com");
//		 	
//		 	int affectedRow = q.executeUpdate();
//		 	System.out.println(affectedRow);
			
//			DELETING THE ROW IN TABLE
			
//			String query = "delete from Userql where username=:username ";
//			Query q = em.createQuery(query);
//			q.setParameter("username","sohan");
//			
//			int affectedrow = q.executeUpdate();
//			System.out.println(affectedrow);
			
//			TYPED QUERY FOR GETING THE WHOLE DATA
//			String query = "select u from Userql u";
//			TypedQuery<Userql>user = em.createQuery(query,Userql.class);
//			List<Userql>list = user.getResultList();
			
			/*
			String query = "select u from Userql u where u.salary>:salary and u.address=:add";
		 	TypedQuery<Userql> q = em.createQuery(query,Userql.class);
		 	q.setParameter("salary", 50000);
		 	q.setParameter("add", "Indore Madhya Pradesh");
			
		 	List<Userql>list = q.getResultList();
			for(Userql u : list) {
				System.out.println("User with salary > 50k and address is indore : "+u.getUsername());
			}
			*/
			/*
			String query = "select u from Userql u where u.username = :username";
			TypedQuery<Userql>q = em.createQuery(query,Userql.class);
			q.setParameter("username","andy");
			
			List<Userql>list = q.getResultList();
			for(Userql u : list) {
				System.out.println(u.getUsername()+" "+u.getEmail()+" "+u.getPassword()+" "+u.getAddress());
			}
			*/
			
//			PAGINATION
			int pageSize = 2;
			int pageNo = 2;
			String query = "select u from Userql u";
			TypedQuery<Userql>q = em.createQuery(query,Userql.class);
			q.setFirstResult((pageNo-1)*pageSize);
			q.setMaxResults(pageNo);
			
			List<Userql>list = q.getResultList();
			
			for(Userql u : list) {
				System.out.println(u.getUsername());
				System.out.println(u.getEmail());
				System.out.println(u.getPassword());
				System.out.println(u.getAddress());
				System.out.println(u.getSalary());	
			}
		 	tx.commit();
		}catch(Exception e) {
			tx.rollback();
		}
	}
}