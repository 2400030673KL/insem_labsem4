package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure();

        String dbUrl = System.getenv("DB_URL");
        String dbUsername = System.getenv("DB_USERNAME");
        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbUrl != null && !dbUrl.trim().isEmpty()) {
            configuration.setProperty("hibernate.connection.url", dbUrl);
        }
        if (dbUsername != null && !dbUsername.trim().isEmpty()) {
            configuration.setProperty("hibernate.connection.username", dbUsername);
        }
        if (dbPassword != null) {
            configuration.setProperty("hibernate.connection.password", dbPassword);
        }

        SessionFactory factory = configuration
                .addAnnotatedClass(Shipment.class)
                .buildSessionFactory();

        Session session = null;

        try {
            session = factory.openSession();
            session.beginTransaction();

            // Insert
            Shipment s1 = new Shipment("Package1", new Date(), "Shipped");
            session.save(s1);

            // Delete using HQL named parameter
            Query query = session.createQuery("delete from Shipment where id = :id");
            query.setParameter("id", s1.getId());
            query.executeUpdate();

            session.getTransaction().commit();
            System.out.println("Operations completed successfully!");

        } catch (Exception exception) {
            System.err.println("Database connection/operation failed. Set DB_URL, DB_USERNAME, and DB_PASSWORD environment variables if your MySQL credentials differ from hibernate.cfg.xml.");
            throw exception;

        } finally {
            if (session != null) {
                session.close();
            }
            factory.close();
        }
    }
}
