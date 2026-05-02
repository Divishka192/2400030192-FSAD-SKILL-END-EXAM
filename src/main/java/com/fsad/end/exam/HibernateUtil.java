package com.fsad.end.exam;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

   
    static {
        try {
        
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");
        
            sessionFactory = configuration.buildSessionFactory();
            
            System.out.println("SessionFactory initialized successfully!");
        } catch (Throwable e) {

            System.err.println("SessionFactory initialization failed!");
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }

   
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

 
    public static void closeSessionFactory() {
        if (sessionFactory != null) {
            sessionFactory.close();
            System.out.println("SessionFactory closed!");
        }
    }
}
