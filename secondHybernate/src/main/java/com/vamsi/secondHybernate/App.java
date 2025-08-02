package com.vamsi.secondHybernate;

import java.util.Scanner;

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
//        Configuration configration = new Configuration();
//        configration.configure("hibernate.cfg.xml");
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session  = factory.openSession();
        Transaction transaction = session.beginTransaction();
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter the id to search/...");
        Employee e = session.get(Employee.class, sc.nextInt());
        System.out.println(e);
        transaction.commit();
        session.close();
        factory.close();
    }
}
