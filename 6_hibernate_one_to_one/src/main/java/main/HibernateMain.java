package main;

import model.Student;

import org.hibernate.Session;

import org.hibernate.Transaction;
import model.Passport;
import model.Student;
import utils.HibernateUtils;

public class HibernateMain{
	public static void main(String args[]) {
		Student st = new Student();
		st.setName("Andrew");
		st.setEmail("Andrew@123");
		st.setPassword("Andrew123");
		
		Passport ps = new Passport();
		ps.setPassport_no("Adfn123ssdI");
		
		st.setPassport(ps);
		Session session = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = null;
		
		try {
			tx = session.beginTransaction();
			session.persist(st);
//			session.persist(ps);
			tx.commit();
		}catch(Exception e) {
			tx.rollback();
			System.out.println(e);
		}
		Student stud = session.get(Student.class, 1);
		System.out.println("Passport Object : "+stud.getPassport());
		System.out.println("Passport Number : "+stud.getPassport().getPassport_no());
	}
}