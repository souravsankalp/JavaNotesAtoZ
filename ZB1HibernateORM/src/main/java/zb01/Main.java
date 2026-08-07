package zb01;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;

        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Student.class)
                    .buildSessionFactory();

            session = sessionFactory.openSession();

            transaction = session.beginTransaction();

            Student student1 = new Student("Rahul", "vellore");
            Student student2 = new Student("Priya", "mellore");

            session.persist(student1);
            session.persist(student2);

            transaction.commit();

            System.out.println("Students saved successfully.");
            System.out.println(student1);
            System.out.println(student2);

        } catch (Exception exception) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            exception.printStackTrace();

        } finally {

            if (session != null) {
                session.close();
            }

            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }
    }
}