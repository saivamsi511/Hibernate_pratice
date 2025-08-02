package com.vamsi.updationhibernate;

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
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Scanner sc = new Scanner(System.in);
		Employee e = session.get(Employee.class, sc.nextInt());
		System.out.println("Current Employee Data: " + e);
		// Ask for updated values
		System.out.print("Enter new name: ");
		String newName = sc.next();

		// Update values
		e.setName(newName);


		Employee e1 = session.merge("Employee", e); // merge,update,saveorupdate
		transaction.commit();

		System.out.println(" Employee updated successfully.");
		transaction.commit();
		session.close();
		factory.close();
	}
}
