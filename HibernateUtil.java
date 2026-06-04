package com.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory factory;

    static {

        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(com.entity.Passenger.class)
                .addAnnotatedClass(com.entity.Ticket.class)
                .buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return factory;
    }
}