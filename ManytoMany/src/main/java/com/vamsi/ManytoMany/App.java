package com.vamsi.ManytoMany;

import java.util.HashSet;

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
        Student s1 = new Student("vamsi","vamsi@gmail.com");
        Student s2 = new Student("sai","sai@gmail.com");
        
        Club c1 = new Club("NCC");
        Club c2 = new Club("dance");
        Club c3 = new Club("singing");
        
        HashSet<Club> set1 = new HashSet<Club>();
        set1.add(c1);
        set1.add(c2);
        
        HashSet<Club> set2 = new HashSet<Club>();
        set2.add(c1);
        set2.add(c3);
        
        HashSet<Student> sset1 = new HashSet<Student>();
        sset1.add(s1);
        sset1.add(s2);
        
        HashSet<Student> sset2 = new HashSet<Student>();
        sset2.add(s1);
        
        HashSet<Student> sset3 = new HashSet<Student>();
        sset3.add(s2);
        
        c1.setStudent(sset1);
        c2.setStudent(sset2);
        c3.setStudent(sset3);
     
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	
    	session.persist(s1);
    	session.persist(s2);
    	
    	transaction.commit();
    	session.close();
    	factory.close();

    }
}
