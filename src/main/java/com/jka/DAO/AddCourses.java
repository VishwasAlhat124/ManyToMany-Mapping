package com.jka.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.jka.Config.Configure;
import com.jka.Entity.Courses;

public class AddCourses {
	
	public static void main(String[] args) {
		
		SessionFactory sf = Configure.getSessionFactory();
		
		Session session = sf.openSession();
		
		Courses course = new Courses("Java", 50000d);
		
		Transaction tx = session.beginTransaction();
		session.save(course);
		tx.commit();
	}
	

}
