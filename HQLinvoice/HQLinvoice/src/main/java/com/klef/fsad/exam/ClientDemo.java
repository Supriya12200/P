package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
	

	public static void main(String[] args)
	{

	Configuration cfg=new Configuration();
	cfg.configure();

	SessionFactory sf=cfg.buildSessionFactory();
	Session session=sf.openSession();

	Transaction tx=session.beginTransaction();
	//delete exixting
	session.createQuery("delete from Invoice").executeUpdate();

	Invoice i1=new Invoice(1,"Laptop","2026-03-12","Paid",50000);
	Invoice i2=new Invoice(2,"Mobile","2026-03-13","Pending",20000);

	session.save(i1);
	session.save(i2);

	tx.commit();

	Query q=session.createQuery("from Invoice");
	List<Invoice> list=q.list();

	for(Invoice i:list)
	{
	System.out.println(i.getId()+" "+i.getName()+" "+i.getDate()+" "+i.getStatus()+" "+i.getAmount());
	}

	session.close();
	sf.close();
	}
	}

