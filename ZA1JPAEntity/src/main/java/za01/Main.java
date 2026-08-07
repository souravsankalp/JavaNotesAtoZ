package za01;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("employeePU");

        EntityManager entityManager =
                factory.createEntityManager();

        entityManager.getTransaction().begin();

        Employee employee = new Employee(25L, "sagar", 1238530.0);

        entityManager.persist(employee);

        entityManager.getTransaction().commit();

        entityManager.close();
        factory.close();

        System.out.println("Employee saved using persistence.xml.");
    }
}