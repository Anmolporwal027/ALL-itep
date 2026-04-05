package model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="stud_MTMHU")
public class Student{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int sid;
	
	@Column(name="studName")
	String studName;
	
	@ManyToMany
	@JoinTable(name="student_course",
				joinColumns=@JoinColumn(name="student_id"),
				inverseJoinColumns =  @JoinColumn(name="course_id")
	)
	List<Course>courses = new ArrayList<>();

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getStudName() {
		return studName;
	}

	public void setStudName(String studName) {
		this.studName = studName;
	}

	public List<Course> getCourses() {
		return courses;
	}

	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}
	
	
}