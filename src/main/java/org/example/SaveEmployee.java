package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SaveEmployee {
    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure();
        SessionFactory factory = configuration.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        Employee employee1 = new Employee();
        employee1.setEmp_name("Simi Pady");
        employee1.setEmail("simip@gamail.com");
        employee1.setPassword("Simip@1");



        int eid1 = (Integer) session.save(employee1);
        System.out.println("Employee save with id: " + eid1);


        transaction.commit();
        session.close();
        factory.close();
    }

}
