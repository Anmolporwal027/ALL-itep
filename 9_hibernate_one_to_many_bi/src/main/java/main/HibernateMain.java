package main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Department;
import model.Employee;
import utils.HibernateUtils;

public class HibernateMain{
	public static void main(String args[]) {
		Department dept = new Department();
		dept.setDeptName("HY");

		Employee e = new Employee();
		e.setEmpname("asdf");

		Employee e1 = new Employee();
		e1.setEmpname("fda");

		dept.addDepartment(e);
		dept.addDepartment(e1);

		Session session = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = null;

		try {
		    tx = session.beginTransaction();
		    session.persist(dept);
		    session.persist(e);
		    session.persist(e1);
		    tx.commit();
		    
		} catch (Exception ex) {
		    ex.printStackTrace();
		    tx.rollback();
		}
		Department d = session.find(Department.class,1);
		for(Employee emp : d.getEmployee()) {
			System.out.println(emp.getEmpname());
		}
		
		Employee emp = session.find(Employee.class,1);
		System.out.println(emp.getDepartment());
	}
}