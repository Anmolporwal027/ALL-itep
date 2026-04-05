package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="StudentCourse")
public class StudentCourse{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int sid;
	
	@Column(name="name")
	String name;
	
	@Column(unique = true)
	String email;
	
	@Column(name="age")
	int age;
	
	@Column(name="course")
	String course;
	
	@Column(name="status")
	String status;
	
	@Column(name="feespaid")
	int feespaid;
	
	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getFeespaid() {
		return feespaid;
	}

	public void setFeespaid(int feespaid) {
		this.feespaid = feespaid;
	}
	
	@Override
	public String toString() {
		return "[id=" + sid + ", name=" + name + ", email=" + email + ", age=" + age + ", course=" + course
				+ ", status=" + status + ", feespaid=" + feespaid + "]";
	}
	
}
