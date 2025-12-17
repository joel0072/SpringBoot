package org.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setFirstName("Joel");
        s1.setAge(23);
        s1.setRollNo(29);

//        Configuration cfg = new Configuration();
//        cfg.addAnnotatedClass(Student.class);
//        cfg.configure();
//
//        SessionFactory sessionFac = cfg.buildSessionFactory();   //This is a heavy weight object so use only one instance per Database

        SessionFactory sessionFac = new Configuration().addAnnotatedClass(Student.class).configure().buildSessionFactory();
        Session session = sessionFac.openSession();

        Transaction x = session.beginTransaction();

        session.persist(s1);
        x.commit();

        System.out.println(s1);
        sessionFac.close();
    }
}