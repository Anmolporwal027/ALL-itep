package utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import model.Department;
import model.Employee;
public class HibernateUtils{
	public static SessionFactory getSessionFactory() {
		Configuration cf = new Configuration();
		cf.addAnnotatedClass(Department.class);
		cf.addAnnotatedClass(Employee.class);
		SessionFactory sessionFactory = cf.configure("hibernate.cfg.xml").buildSessionFactory();
		
		return sessionFactory;
	}
}