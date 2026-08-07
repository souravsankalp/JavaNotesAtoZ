package zb02;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.List;

public class TeacherDao {

    /*
     * CREATE
     */
    public Teacher saveTeacher(Teacher teacher) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(teacher);

            transaction.commit();

            return teacher;

        } catch (Exception exception) {

            if (transaction != null &&
                    transaction.getStatus().canRollback()) {
                transaction.rollback();
            }

            System.err.println(
                    "Error while saving teacher: "
                            + exception.getMessage()
            );

            throw exception;
        }
    }

    /*
     * READ BY ID
     */
    public Teacher getTeacherById(int teacherId) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.find(Teacher.class, teacherId);

        } catch (Exception exception) {

            System.err.println(
                    "Error while fetching teacher: "
                            + exception.getMessage()
            );

            return null;
        }
    }

    /*
     * READ ALL
     */
    public List<Teacher> getAllTeachers() {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session
                    .createQuery(
                            "FROM Teacher",
                            Teacher.class
                    )
                    .getResultList();

        } catch (Exception exception) {

            System.err.println(
                    "Error while fetching teachers: "
                            + exception.getMessage()
            );

            return Collections.emptyList();
        }
    }

    /*
     * UPDATE
     */
    public Teacher updateTeacher(Teacher teacher) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Teacher updatedTeacher = session.merge(teacher);

            transaction.commit();

            return updatedTeacher;

        } catch (Exception exception) {

            if (transaction != null &&
                    transaction.getStatus().canRollback()) {
                transaction.rollback();
            }

            System.err.println(
                    "Error while updating teacher: "
                            + exception.getMessage()
            );

            throw exception;
        }
    }

    /*
     * DELETE
     */
    public boolean deleteTeacher(int teacherId) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Teacher teacher =
                    session.find(Teacher.class, teacherId);

            if (teacher == null) {
                transaction.rollback();
                return false;
            }

            session.remove(teacher);

            transaction.commit();

            return true;

        } catch (Exception exception) {

            if (transaction != null &&
                    transaction.getStatus().canRollback()) {
                transaction.rollback();
            }

            System.err.println(
                    "Error while deleting teacher: "
                            + exception.getMessage()
            );

            return false;
        }
    }
}
