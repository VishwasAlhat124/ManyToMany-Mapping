package com.jka.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.jka.Config.Configure;
import com.jka.Entity.Student;

public class AddStudents {
	
public static void main(String[] args) {
		
		SessionFactory sf = Configure.getSessionFactory();
		
		Session session = sf.openSession();
		
		Student student = new Student("Shardul", 22);	
		
		Transaction tx = session.beginTransaction();
		session.save(student);
		tx.commit();
	}

}
