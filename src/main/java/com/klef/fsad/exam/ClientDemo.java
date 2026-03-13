package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{

public static void main(String[] args)
{

Configuration cfg =
new Configuration();

cfg.configure("hibernate.cfg.xml");

SessionFactory sf =
cfg.buildSessionFactory();

Session session =
sf.openSession();

Transaction tx =
session.beginTransaction();


// INSERT RECORD

CustomerAccount c =
new CustomerAccount();

c.setName("Suvarna");

c.setDescription("Savings Account");

c.setDate(new Date());

c.setStatus("Active");

c.setBalance(45000);

session.save(c);

System.out.println("Record Inserted");



// UPDATE RECORD

CustomerAccount c1 =
session.get(CustomerAccount.class,1);

if(c1!=null)
{

c1.setName("Suvarna Ch");

c1.setStatus("Inactive");

session.update(c1);

System.out.println("Record Updated");

}

tx.commit();

session.close();

sf.close();

}

}