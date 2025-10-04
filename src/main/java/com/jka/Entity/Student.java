package com.jka.Entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int sid;                                      //Primary key of Student table
	@Column(name = "Student_name")
	private String sname;
	@Column(name = "Student_Age")
	private int age;
	
	
	@ManyToMany
    @JoinTable(
        name = "studentcourses",               // Denote the table name in which the foreign key of both student and course will be shown
        joinColumns = @JoinColumn(name = "student_id"), // foreign key in join table pointing to Student Table
        inverseJoinColumns = @JoinColumn(name = "course_id") // foreign key in join table pointing to Csourse Table
    )
	private List<Courses> course;


	public Student() {
		super();
	}


	public Student(String sname, int age) {
		super();
		this.sname = sname;
		this.age = age;
	}


	public Student(String sname, int age, List<Courses> course) {
		super();
		this.sname = sname;
		this.age = age;
		this.course = course;
	}


	public Student(int sid, String sname, int age, List<Courses> course) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.age = age;
		this.course = course;
	}


	public int getSid() {
		return sid;
	}


	public void setSid(int sid) {
		this.sid = sid;
	}


	public String getSname() {
		return sname;
	}


	public void setSname(String sname) {
		this.sname = sname;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public List<Courses> getCourse() {
		return course;
	}


	public void setCourse(List<Courses> course) {
		this.course = course;
	}


	public void display() {
		System.out.println("______________________");
		System.out.println("Student ID: "+sid);
		System.out.println("Student name: "+sname);
		System.out.println("Student Age: "+age);
		System.out.println("Courses: " + getCourse());
		System.out.println("______________________");
		
	}
	
	
}
