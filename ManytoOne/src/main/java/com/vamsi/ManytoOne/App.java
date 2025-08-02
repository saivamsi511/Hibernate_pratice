package com.vamsi.ManytoOne;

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
        Village village = new Village();
        village.setName("mavillapadu");
        village.setDistrict("Tirupati");
        
        House house = new House();
        house.setHouse_number("0-134");
        house.setOwner_name("saivamsi");
        
        house.setVillage(village);
        
        House house1 = new House();
        house1.setHouse_number("00001");
        house1.setOwner_name("king");
        
        house1.setVillage(village);
        
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	session.persist(village);
    	session.persist(house);
    	session.persist(house1);
    	
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
