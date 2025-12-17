package org.example;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFac = new Configuration()
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();
        Session session = sessionFac.openSession();

        //Query query = session.createQuery("from Laptop where id=2");
        //Query query = session.createQuery("from Laptop where Processor like 'i5'");
        //Query query = session.createQuery("from Laptop where id=?1");   //The numbering after ? is mandatory
        //query.setParameter(1, 1);
        //Query query = session.createQuery("select name from Laptop where id=1");
//        List<Laptop> ls = query.getResultList();
//        System.out.println(ls);

        Query query = session.createQuery("select name, id from Laptop where Processor=?1"); //?Parameter not allowed in choosing columns
        query.setParameter(1, "i7");
        List<Object[]> str = query.getResultList();

        for(Object[] obj:str){
            System.out.println(obj[0] + " " + obj[1]);
        }
    }
}