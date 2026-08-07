package zb02;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        TeacherDao teacherDao = new TeacherDao();

        try {

            // =====================================
            // CREATE
            // =====================================

            Teacher teacher = new Teacher(
                    "Anita Sharma",
                    "Mathematics",
                    55000,
                    "anita.sharma@example.com"
            );

            Teacher savedTeacher =
                    teacherDao.saveTeacher(teacher);

            System.out.println(
                    "Teacher created successfully:"
            );

            System.out.println(savedTeacher);

            int teacherId = savedTeacher.getId();

            // =====================================
            // READ BY ID
            // =====================================

            Teacher fetchedTeacher =
                    teacherDao.getTeacherById(teacherId);

            if (fetchedTeacher != null) {
                System.out.println(
                        "\nTeacher fetched by ID:"
                );

                System.out.println(fetchedTeacher);
            } else {
                System.out.println(
                        "\nTeacher not found."
                );
            }

            // =====================================
            // UPDATE
            // =====================================

            if (fetchedTeacher != null) {

                fetchedTeacher.setSubject("Computer Science");
                fetchedTeacher.setSalary(65000);

                Teacher updatedTeacher =
                        teacherDao.updateTeacher(fetchedTeacher);

                System.out.println(
                        "\nTeacher updated successfully:"
                );

                System.out.println(updatedTeacher);
            }

            // =====================================
            // READ ALL
            // =====================================

            List<Teacher> teachers =
                    teacherDao.getAllTeachers();

            System.out.println("\nAll teachers:");

            for (Teacher currentTeacher : teachers) {
                System.out.println(currentTeacher);
            }

            // =====================================
            // DELETE
            // =====================================

            boolean deleted =
                    teacherDao.deleteTeacher(teacherId);

            if (deleted) {
                System.out.println(
                        "\nTeacher deleted successfully."
                );
            } else {
                System.out.println(
                        "\nTeacher could not be deleted."
                );
            }

        } finally {
            HibernateUtil.shutdown();
        }
    }
}
