package com.vamsi.OnetoOne;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */


public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter street,city,state,pincode");
        
        String street = sc.next();
        String city = sc.next();
        String state = sc.next();
        int pincode = sc.nextInt();
        
        Address address = new Address(street,city,state,pincode);
        
        System.out.println("Enter student name , email, phone");
        
        String name = sc.next();
        String email = sc.next();
        int phone = sc.nextInt();
        
        Student student1 = new Student(name,email,phone);
        
        student1.setAddr(address);
        
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		session.persist(student1);
//		Student s = session.get(Student.class, 1);
//		System.out.println(s);
		transaction.commit();
		session.close();
		factory.close();
    }
}
