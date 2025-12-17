package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Laptop laptop = new Laptop();
        laptop.setName("Samsung");
        laptop.setId(1);
        laptop.setProcessor("i7");

        Developer developer = new Developer();
        developer.setName("Joel");
        developer.setId(101);
        developer.setDesignation("Manager");
        developer.setLaptop(laptop);

        SessionFactory sessionFac = new Configuration()
                .addAnnotatedClass(Developer.class)
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();

        Session session = sessionFac.openSession();
        Transaction tx = session.beginTransaction();

        session.persist(laptop);
        session.persist(developer);

        tx.commit();
    }
}