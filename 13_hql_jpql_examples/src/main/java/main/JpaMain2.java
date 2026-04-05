package main;

import java.util.ArrayList;
import java.util.List;

import entity.Userql;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class JpaMain2{
	public static void main(String args[]) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mypunit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		
		try {
//			TOTAL ROWS USING COUNT
			/*
			String query = "select count(*) from Userql u";
			TypedQuery<Long>q = em.createQuery(query,Long.class);
			Long count = q.getSingleResult();
			System.out.println("Total number of rows : "+count);
			
			List<Long>list = q.getResultList();
			for(Long u : list) {
				System.out.println(u);
			}
			*/
			
//			MINIMUM SALARY USING MIN SALARY
			/*
			String query = "select min(u.salary) from Userql u";
			TypedQuery<Integer>q = em.createQuery(query,Integer.class);
			Integer salary = q.getSingleResult();
			System.out.println("Minimum salary : "+salary);
			*/
			
//			MAXIMUM SALARY USING MAX FUNCTION
			/*
			String query = "select max(u.salary) from Userql u";
			TypedQuery<Integer>q = em.createQuery(query,Integer.class);
			Integer salary = q.getSingleResult();
			System.out.println("Maximum salary : "+salary);
			*/
			
//			Average salary
			/*
			String query = "select avg(u.salary) from Userql u";
			TypedQuery<Double>q = em.createQuery(query,Double.class);
			Double avgsalary = q.getSingleResult();
			System.out.println("Average salary : "+avgsalary);
			*/
			
//			SUM OF TOTAL SALARY 
			/*
			String query = "select sum(u.salary) from Userql u";
			TypedQuery<Long>q = em.createQuery(query,Long.class);
			Long sum = q.getSingleResult();
			
			System.out.println("Sum of salary : "+sum);
			*/
			
			/*
			String query = "select max(u.salary) from Userql u";
			TypedQuery<Integer>q = em.createQuery(query,Integer.class);
			Integer maxsalary = q.getSingleResult();
			System.out.println("Maximum salary : "+maxsalary);
			
			String query1 = "select u.username from Userql u where u.salary=:maxsalary";
			TypedQuery<String>q1 = em.createQuery(query1,String.class);
			q1.setParameter("maxsalary", maxsalary);
			String name = q1.getSingleResult();
			
			System.out.println("User with maximum salary "+name);
			*/
			
			/*
			String query = "select u.username, u.address from Userql u where u.salary>:sal";
			TypedQuery<Object[]>q = em.createQuery(query,Object[].class);
			q.setParameter("sal",90000);
			List<Object[]>list = q.getResultList();
			for(Object[] obj : list) {
				System.out.println(obj[0] + "   "+ obj[1]);
			}
			*/
			
			String query = "select u.username,count(*) from Userql u group by u.username";
			TypedQuery<Object[]>q = em.createQuery(query,Object[].class);
			List<Object[]>list = q.getResultList();
			for(Object[] obj : list) {
				System.out.println("Name : "+obj[0]+" Count : "+obj[1]);
			}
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