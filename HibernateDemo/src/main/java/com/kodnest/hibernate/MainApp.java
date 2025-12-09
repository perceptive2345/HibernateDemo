package com.kodnest.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {
public static void main(String[] args) {
	Configuration configuration = new Configuration();
    configuration.configure("hibernate.cfg.xml");  // loads cfg file

    SessionFactory factory = configuration.buildSessionFactory();
    Session session = factory.openSession();
    Transaction transaction = session.beginTransaction();
    transaction.commit();
    session.close();
    factory.close();
}
}
