package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {
        // 1. Configure and Build SessionFactory
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        
        try {
            // --- Part 1: Insert 3 Records ---
            transaction = session.beginTransaction();
            
            Booking booking1 = new Booking("Alice Smith", "2026-05-05", "CONFIRMED", 150.0);
            Booking booking2 = new Booking("Bob Johnson", "2026-05-10", "PENDING", 200.50);
            Booking booking3 = new Booking("Charlie Brown", "2026-05-12", "CANCELLED", 0.0);
            
            // Use persist() to save the objects to the database
            session.persist(booking1);
            session.persist(booking2);
            session.persist(booking3);
            
            transaction.commit();
            System.out.println("3 records inserted successfully!\n");
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        
        try {
            // --- Part 2: Fetch all records using HQL ---
            System.out.println("Fetching all records using HQL without WHERE clause:");
            System.out.println("-------------------------------------------------------");
            
            // HQL Query to select all from Booking entity
            String hql = "from Booking";
            Query<Booking> query = session.createQuery(hql, Booking.class);
            List<Booking> bookings = query.getResultList();
            
            // Iterate and print the fetched records
            for (Booking b : bookings) {
                System.out.println(b);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Clean up resources
            session.close();
            sessionFactory.close();
        }
    }
}
