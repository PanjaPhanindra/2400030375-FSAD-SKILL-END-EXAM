package com.klef.fsad.Exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main(String[] args) 
    {
    	Configuration cfg = new Configuration();

    	cfg.configure("hibernate.cfg.xml");

    	cfg.addAnnotatedClass(Department.class);

    	SessionFactory factory = cfg.buildSessionFactory();

    	Session session = factory.openSession();

        // INSERT

        session.beginTransaction();

        Department dept = new Department(
                "CSE",
                "Computer Science Department",
                new Date(),
                "Active"
        );

        session.save(dept);

        System.out.println("Inserted Department ID : " + dept.getId());

        session.getTransaction().commit();

        // DELETE

        session.beginTransaction();

        Department d = session.get(Department.class, dept.getId());

        if(d != null)
        {
            session.delete(d);
            System.out.println("Department Deleted");
        }
        else
        {
            System.out.println("Department Not Found");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}