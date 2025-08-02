package com.vamsi.onetomany;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Course course1 = new Course("Java");
    	Course course2 = new Course("Python");
    	Course course3 = new Course("Html");
    	Course course4 = new Course("Css");
    	
    	ArrayList<Course> al = new ArrayList<>();
    	al.add(course1);
    	al.add(course2);
    	al.add(course3);
    	al.add(course4);
    	
    	Student student = new Student("vamsi","sai@gmail.com",94849);
    	student.setCourse(al);
    	
    	Student student1 = new Student("vamsi","sai@gmail.com",94849);
    	student1.setCourse(al);
    	
    	
    	course1.setStudent(student1);
    	course2.setStudent(student1);
    	
    	course1.setStudent(student);
    	course2.setStudent(student);
    	course3.setStudent(student);
    	course4.setStudent(student);
    
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	session.persist(student);
    	session.persist(student1);
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
