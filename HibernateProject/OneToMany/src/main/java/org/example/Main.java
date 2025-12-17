package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Laptop laptop1 = new Laptop();
        laptop1.setName("Acer");
        laptop1.setId(4);
        laptop1.setProcessor("i9");

        Laptop laptop2 = new Laptop();
        laptop2.setName("ASUS");
        laptop2.setId(5);
        laptop2.setProcessor("i6");

        Developer developer = new Developer();
        developer.setName("Rahul");
        developer.setId(103);
        developer.setDesignation("TL");
        developer.setLaptops(Arrays.asList(laptop2, laptop1));

        laptop1.setDeveloper(developer);
        laptop2.setDeveloper(developer);

        SessionFactory sessionFac = new Configuration()
                .addAnnotatedClass(Developer.class)
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();

        Session session = sessionFac.openSession();
        Transaction tx = session.beginTransaction();

        session.persist(laptop1);
        session.persist(laptop2);
        session.persist(developer);

        tx.commit();
    }
}