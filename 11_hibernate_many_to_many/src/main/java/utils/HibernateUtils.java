package utils;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import model.Course;
import model.Student;

public class HibernateUtils{
	public static SessionFactory getSessionFactroy() {
		Configuration configuration = new Configuration();
		configuration.addAnnotatedClass(Student.class);
		configuration.addAnnotatedClass(Course.class);
		SessionFactory sessionFactory = configuration.configure("hibernate.cfg.xml").buildSessionFactory();
		return sessionFactory;
	}
}