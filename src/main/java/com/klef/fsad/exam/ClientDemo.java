package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
public static void main(String[] args)
{
SessionFactory sf=new Configuration().configure().buildSessionFactory();
Session s=sf.openSession();

Transaction t=s.beginTransaction();

Delivery d=new Delivery();
d.setId(1);
d.setName("Food Delivery");
d.setDate("11-03-2026");
d.setStatus("Delivered");

s.save(d);

t.commit();

s.beginTransaction();

Query q=s.createQuery("delete from Delivery where id=?1");
q.setParameter(1,1);
q.executeUpdate();

s.getTransaction().commit();

s.close();
}
}