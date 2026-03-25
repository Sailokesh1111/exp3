package com.klu.main;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import com.klu.entity.*;

public class ProductApp {

    public static void main(String[] args) {

        Configuration config = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sf = config.buildSessionFactory();

        Session s = sf.openSession();
        Transaction tx = s.beginTransaction();

        // IDENTITY
        ProductIdentity p1 = new ProductIdentity("Laptop", 75000);
        ProductIdentity p2 = new ProductIdentity("Mobile", 20000);

        s.persist(p1);
        s.persist(p2);

        // AUTO
        ProductAuto a1 = new ProductAuto("Tablet", 30000);
        s.persist(a1);

        // SEQUENCE
        ProductSequence s1 = new ProductSequence("Watch", 5000);
        s.persist(s1);

        // TABLE
        ProductTable t1 = new ProductTable("Headphones", 3000);
        s.persist(t1);

        tx.commit();
        s.close();

        sf.close();

        System.out.println("Experiment 3 Executed Successfully");
    }
}