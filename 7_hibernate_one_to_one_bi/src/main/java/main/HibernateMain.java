package main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Student;
import model.Passport;
import utils.HibernateUtils;
public class HibernateMain{
	public static void main(String args[]) {
		Session session = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = null;
		
		Student stud = new Student();
		stud.setName("Simon sim");
		stud.setEmail("Simon@gamila.com");
		stud.setPassword("123");
		
		Passport ps = new Passport();
		ps.setP_no("1234asjdf");
		
		stud.setPassport(ps);
		try {
			tx = session.beginTransaction();
			session.persist(stud);
			tx.commit();
		}catch(Exception e) {
			tx.rollback();
		}
		
		
		Student s = session.get(Student.class, 1);
		System.out.println("Passport Number "+s.getPassport().getP_no());
		System.out.println("Passport Object "+s.getPassport());
	
		Passport p = session.get(Passport.class, 1);
		System.out.println("Student Name "+p.getStudent().getName());
		System.out.println("Student Name "+p.getStudent().getEmail());
	}
}