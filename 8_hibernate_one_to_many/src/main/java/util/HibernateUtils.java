package util;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import model.Department;
import model.Employee;

public class HibernateUtils{
	public static SessionFactory getSessionFactory() {
		
		Configuration configuration = new Configuration();
		configuration.addAnnotatedClass(Department.class);
		configuration.addAnnotatedClass(Employee.class);
		SessionFactory sessionFactory = configuration.configure("hibernate.cfg.xml").buildSessionFactory();
		return sessionFactory;
	}
}