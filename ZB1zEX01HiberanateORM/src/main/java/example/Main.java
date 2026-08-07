package example;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import org.hibernate.Session;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SessionFactory sf= new Configuration()
				 .configure("hibernate.cfg.xml")
				 .addAnnotatedClass(Institute.class)
				 .buildSessionFactory();
		
		
		Session session = sf.openSession();
		Transaction t = session.beginTransaction();
		
		Institute i =new Institute("iter", true);
		Institute i2 =new Institute("kitt", true);
		
		session.persist(i2);
		session.persist(i);
		
		t.commit();
		
		System.out.println(i);
		System.out.println(i2);

	}

}
