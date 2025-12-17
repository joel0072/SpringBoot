package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFac = new Configuration()
                .addAnnotatedClass(Student.class)
                .configure()
                .buildSessionFactory();

        Session session = sessionFac.openSession();

        Student s1 = session.find(Student.class, 29);     //Get the Record of the Specified ID
        System.out.println(s1);

        Transaction tx =  session.beginTransaction();

        Student s2 = new Student();
        s2.setRollNo(29);
        s2.setAge(25);
        s2.setFirstName("John");

        session.merge(s2);          //gets the data with the provided ID and then updates rest of its values

        Student s3 = session.find(Student.class, 31);
        session.remove(s3);      //For remove we need the whole object, so first get the Object using the find method and the put that object  here

        tx.commit();
        session.close();
        sessionFac.close();
    }
}