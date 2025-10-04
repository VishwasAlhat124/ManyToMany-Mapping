package com.jka.Config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.jka.Entity.Courses;
import com.jka.Entity.Student;
import com.jka.Entity.StudentCourses;

public class Configure {
	
	public static SessionFactory getSessionFactory() {
		
		Configuration cfg = new Configuration();
		
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);
		cfg.addAnnotatedClass(Courses.class);
		cfg.addAnnotatedClass(StudentCourses.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		
		return sf;
	}

}
