package com.jka.DAO;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.jka.Config.Configure;
import com.jka.Entity.Student;

public class GetStudents {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		SessionFactory sf = Configure.getSessionFactory();

		Session session = sf.openSession();
		
		System.out.println("Enter the Student id to search:");
		int idOpt =sc.nextInt();
		
		
		Student student = session.get(Student.class, idOpt);
		
		student.display();
		
		sc.close();
		
	}

}
