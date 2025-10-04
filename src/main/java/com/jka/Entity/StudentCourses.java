package com.jka.Entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class StudentCourses {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int scid;
	@ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Courses course;
	
	public StudentCourses() {
		super();
	}

	public StudentCourses(Student student, Courses course) {
		super();
		this.student = student;
		this.course = course;
	}

	public StudentCourses(int scid, Student student, Courses course) {
		super();
		this.scid = scid;
		this.student = student;
		this.course = course;
	}

	public int getScid() {
		return scid;
	}

	public void setScid(int scid) {
		this.scid = scid;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Courses getCourse() {
		return course;
	}

	public void setCourse(Courses course) {
		this.course = course;
	}


	public void display() {
		System.out.println("______________________");
		System.out.println("Courses: " + getCourse());
		System.out.println("______________________");
	}

}
