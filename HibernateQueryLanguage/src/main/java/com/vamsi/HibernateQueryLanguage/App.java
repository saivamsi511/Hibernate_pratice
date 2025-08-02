package com.vamsi.HibernateQueryLanguage;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        
    	String hql = "FROM Employee where salary > 30000";
    	 SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
         Session session = factory.openSession();
     	Transaction transaction = session.beginTransaction();
     	Query query = session.createQuery(hql,Employee.class);
     	List<Employee> ll = query.getResultList();
     	Iterator<Employee> it = ll.iterator();
     	
     	while(it.hasNext()) {
     		System.out.println(it.next());
     	}
     	transaction.commit();
    	session.close();
    	factory.close();
    }
}
