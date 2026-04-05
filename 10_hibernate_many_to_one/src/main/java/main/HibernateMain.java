package main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Department;
import model.Employee;
import utils.HibernateUtils;

public class HibernateMain{
	public static void main(String args[]) {
		Department dept = new Department();
		dept.setDept_name("SD");
		Employee emp1 = new Employee();
		emp1.setName("Raji");
		emp1.setDepartment(dept);
		Employee emp2 = new Employee();
		emp2.setName("shyamu");
		emp2.setDepartment(dept);
		Employee emp3 = new Employee();
		emp3.setName("Ramu");
		emp3.setDepartment(dept);
		
		Session session = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = null;
		
		try {
			tx = session.beginTransaction();
			session.persist(dept);
			session.persist(emp1);
			session.persist(emp2);
			session.persist(emp3);
			
			tx.commit();
			
		}catch(Exception e) {
			tx.rollback();
		}
		
	}
}