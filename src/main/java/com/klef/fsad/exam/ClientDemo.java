package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // I. INSERT using persistent object
        Movie m = new Movie();
        m.setName("Inception");
        m.setReleaseDate(new Date());
        m.setStatus("Released");
        m.setBudget(160.0);
        m.setGenre("Sci-Fi");

        session.save(m);

        tx.commit();
        session.close();

        System.out.println("Movie inserted successfully!");

        // II. UPDATE using HQL (positional parameters)
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        String hql = "update Movie set name=?1, status=?2 where id=?3";
        Query query = session2.createQuery(hql);

        query.setParameter(1, "Inception Updated");
        query.setParameter(2, "Blockbuster");
        query.setParameter(3, m.getId());

        int rows = query.executeUpdate();

        tx2.commit();
        session2.close();

        System.out.println("Rows Updated: " + rows);
    }
}