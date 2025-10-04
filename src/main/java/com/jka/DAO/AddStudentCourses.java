package com.jka.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.jka.Config.Configure;
import com.jka.Entity.Courses;
import com.jka.Entity.Student;
import com.jka.Entity.StudentCourses;

public class AddStudentCourses {

	public static void main(String[] args) {

		SessionFactory sf = Configure.getSessionFactory();

		Session session = sf.openSession();
		
		Student student = new Student();
		student.setSid(2);
		
		Courses course = new Courses();
		course.setCid(2);
		
		StudentCourses sc = new StudentCourses(student, course);
		
		
		Transaction tx = session.beginTransaction();
		session.save(sc);
		tx.commit();
	}

}
