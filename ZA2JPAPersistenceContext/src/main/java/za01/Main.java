package za01;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory factory = null;
        EntityManager entityManager = null;

        try {
            factory = Persistence.createEntityManagerFactory("employeePU");
            entityManager = factory.createEntityManager();

            Long employeeId = 9L;

            entityManager.getTransaction().begin();

            Employee employee = entityManager.find(Employee.class, employeeId);

            if (employee == null) {
                employee = new Employee(employeeId, "sagar", 50000.0);
                entityManager.persist(employee);
                System.out.println("Employee inserted successfully.");
            } else {
                System.out.println("Employee already exists.");
            }

            entityManager.getTransaction().commit();

            Employee employee1 = entityManager.find(Employee.class, employeeId);
            Employee employee2 = entityManager.find(Employee.class, employeeId);

            System.out.println(employee1);
            System.out.println(employee2);
            System.out.println("Are both references the same object? " + (employee1 == employee2));

            entityManager.getTransaction().begin();

            Employee managedEmployee = entityManager.find(Employee.class, employeeId);
            managedEmployee.setSalary(50000.0);

            entityManager.getTransaction().commit();

            System.out.println("Employee salary updated automatically.");

            entityManager.clear();

            Employee employeeAfterClear = entityManager.find(Employee.class, employeeId);

            System.out.println("After clear, same object? " + (managedEmployee == employeeAfterClear));

        } catch (Exception exception) {
            exception.printStackTrace();

            if (entityManager != null && entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
        } finally {
            if (entityManager != null) {
                entityManager.close();
            }

            if (factory != null) {
                factory.close();
            }
        }
    }
}