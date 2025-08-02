package com.vamsi.Employe_Management_System_usingHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class App 
{
	Scanner sc = new Scanner(System.in);
	static SessionFactory factory = null;
	
	static {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}
	public void addEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		System.out.println("Enter the Name:-");
		String name = sc.next();
		
		System.out.println("Enter the age:-");
		int age = sc.nextInt();
		
		System.out.println("Enter the address:-");
		String address = sc.next();
		
		System.out.println("Enter the marks:-");
		int marks = sc.nextInt();
		Employee emp = new Employee(name,age,address,marks);
		session.persist("Employeee.class", emp);
		transaction.commit();
		session.close();
	}
	
	public void removeEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("performing deletion:-");
		Employee e = getEmployee();
		if(e != null)
        	session.remove(e);
        else
        	System.out.println("Invalid id entered");
        transaction.commit();
        session.close();
	}
	
	public Employee getEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the id to get details:-");
		int id = sc.nextInt();
		Employee e = session.get(Employee.class, id);
		if (e != null)
			System.out.println(e);
		else 
			System.out.println("Invalid");
		transaction.commit();
        session.close();
        return e;
	}
	
	public void updateEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("performing updation:-");
		Employee e = getEmployee();
		System.out.println("press 1 to update name");
		System.out.println("press 2 to update age");
		System.out.println("press 3 to update address");
		System.out.println("press 4 to update marks");
		int choice = sc.nextInt();
		switch(choice) {
		case 1 :
			System.out.println("Enter the name to update");
			String name = sc.next();
			e.setName(name);
			e = session.merge("Employee.class",e);
			System.out.println(e);
			transaction.commit();
			session.close();
			break;
		case 2 :
			System.out.println("Enter the age to update");
			int age = sc.nextInt();
			e.setAge(age);
			e = session.merge("Employee",e);
			System.out.println(e);
			transaction.commit();
			session.close();
			break;
		case 3 :
			System.out.println("Enter the address to update");
			String address = sc.next();
			e.setAddress(address);
			e = session.merge("Employee",e);
			System.out.println(e);
			transaction.commit();
			session.close();
			break;
		case 4 :
			System.out.println("Enter the marks to update");
			int marks = sc.nextInt();
			e.setMarks(marks);
			e = session.merge("Employee",e);
			System.out.println(e);
			transaction.commit();
			session.close();
			break;
		default :
			System.out.println("Wrong choice choose correct one..");
			updateEmployee();
	}
}
	
    public static void main( String[] args )
    {
        while(true) {
        	App app = new App();
        	Scanner sc = new Scanner(System.in);
        	System.out.println("welcome to Employee management system.");
        	System.out.println("select one number");
        	System.out.println("press 1 for add employee");
        	System.out.println("press 2 for remove employee");
        	System.out.println("press 3 for update employee");
        	System.out.println("press 4 for get employee");
        	int n = sc.nextInt();
        	switch(n) {
        	case 1: 
        		app.addEmployee();
        		break;
        	case 2: 
        		app.removeEmployee();
        		break;
        	case 3: 
        		app.updateEmployee();
        		break;
        	case 4: 
        		app.getEmployee();
        		break;
        	default:
        		System.out.println("Thanks for using this..");
        		return;
        	}
        }
    }
}
