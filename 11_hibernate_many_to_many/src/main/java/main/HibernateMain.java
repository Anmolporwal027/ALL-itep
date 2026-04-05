package main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Course;
import model.Student;
import utils.HibernateUtils;

public class HibernateMain{
	public static void main(String args[]) {
		Student st = new Student();
		st.setStudName("Rj");
		
		Student st1 = new Student();
		st1.setStudName("Raja");
		
		Course c = new Course();
		c.setCname("Java");
		Course c1 = new Course();
		c1.setCname("Python");
		
		st.getCourses().add(c);
		st.getCourses().add(c1);
		
		st1.getCourses().add(c1);
		
		Session session = HibernateUtils.getSessionFactroy().openSession();
		Transaction tx = null;
		
		try {
			tx = session.beginTransaction();
			session.persist(c);
			session.persist(c1);
			session.persist(st);
			session.persist(st1);
			tx.commit();
		}catch(Exception e) {
			tx.rollback();
		}
	}
}