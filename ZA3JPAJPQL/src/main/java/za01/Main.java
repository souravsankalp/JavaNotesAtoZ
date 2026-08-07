package za01;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("employeePU");

        EntityManager entityManager =
                factory.createEntityManager();

        String jpql = "SELECT e FROM Employee e";

        List<Employee> employees =
                entityManager.createQuery(jpql, Employee.class)
                             .getResultList();

        System.out.println("\nEmployees:");

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.println("==================");

        String jpql1 = "SELECT e FROM Employee e WHERE e.salary > 70000";

        List<Employee> employees1 =
                entityManager.createQuery(jpql1, Employee.class)
                             .getResultList();

        System.out.println("\nEmployees with salary greater than 70000:");

        for (Employee employee : employees1) {
            System.out.println(employee);
        }

        String jpql2 =
                "SELECT e.salary, COUNT(e) " +
                "FROM Employee e " +
                "GROUP BY e.salary";

        List<Object[]> result =
                entityManager.createQuery(jpql2, Object[].class)
                             .getResultList();

        System.out.println("\nSalary group result:");

        for (Object[] row : result) {
            Double salary = (Double) row[0];
            Long count = (Long) row[1];

            System.out.println("Salary = " + salary + " Count = " + count);
        }

        entityManager.close();
        factory.close();
    }
}