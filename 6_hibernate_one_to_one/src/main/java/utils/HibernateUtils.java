package utils;
import org.hibernate.SessionFactory;  
import org.hibernate.cfg.Configuration;
import model.Student;
import model.Passport;

public class HibernateUtils{
	public static SessionFactory getSessionFactory() {
		Configuration configuration = new Configuration();
		configuration.addAnnotatedClass(Student.class);
		configuration.addAnnotatedClass(Passport.class);
		SessionFactory sessionFactory = configuration.configure("hibernate.cfg.xml").buildSessionFactory();
		return sessionFactory;
	}
}