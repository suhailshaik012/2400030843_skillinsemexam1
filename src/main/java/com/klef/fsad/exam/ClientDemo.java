
package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert record using persistent object
        Shipment s = new Shipment();
        s.setId(1);
        s.setName("Amazon Package");
        s.setDate("2026-03-11");
        s.setStatus("Shipped");

        session.save(s);
        System.out.println("Shipment inserted successfully");

        tx.commit();

        // Delete using HQL with named parameter
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        String hql = "delete from Shipment where id = :sid";
        Query q = session2.createQuery(hql);
        q.setParameter("sid", 1);

        int result = q.executeUpdate();
        System.out.println("Deleted Records: " + result);

        tx2.commit();

        session.close();
        session2.close();
    }
}
