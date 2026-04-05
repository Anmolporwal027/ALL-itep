package model;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="emp_MTOUH")
public class Employee{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int eid;
	
	@Column(name="name")
	String name;
	
//	dept_id is the foreign key column in the Employee table
//	department is the Java object that this foreign key connects to and with this object we can get name of dept
	@ManyToOne
	@JoinColumn(name="dept_id")
	Department department;

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}
	
	
	
}