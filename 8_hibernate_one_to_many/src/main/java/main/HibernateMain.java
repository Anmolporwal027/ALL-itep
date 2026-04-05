package main;
import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Department;
import model.Employee;
import util.HibernateUtils;
public class HibernateMain{
	public static void main(String args[]) {
		Department dept = new Department();
		dept.setName("Physics");
		
		Employee e = new Employee();
		e.setEmpName("Mohit");
		Employee e1 = new Employee();
		e1.setEmpName("Udit");
		
		dept.getEmployees().add(e);
		dept.getEmployees().add(e1);
		
		Session session = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = null;
		
		try {
			tx= session.beginTransaction();
			session.persist(dept);
			tx.commit();
		}catch(Exception exception) {
			System.out.println("Rollback Takes Place");
			tx.rollback();
		}
		
//		Department d = session.get(Department.class,1);
//		System.out.println("Employee data ");
//		for(Employee employe : d.getEmployees()) {
//			System.out.println(" name : "+employe.getEmpName());
//		}
		
	}
}