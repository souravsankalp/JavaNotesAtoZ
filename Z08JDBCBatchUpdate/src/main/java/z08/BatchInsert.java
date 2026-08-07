package z08;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BatchInsert {

    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/test"
            + "?useSSL=false&allowPublicKeyRetrieval=true";

    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {

        String[][] students = {
                {"Amit", "Delhi"},
                {"Rahul", "Mumbai"},
                {"Priya", "Pune"},
                {"Sourav", "Kolkata"},
                {"Anita", "Chennai"}
        };

        String sql =
                "INSERT INTO students(name, city) VALUES (?, ?)";

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            conn.setAutoCommit(false);

            try (
                    PreparedStatement ps =
                            conn.prepareStatement(sql)
            ) {
                for (String[] student : students) {

                    ps.setString(1, student[0]);
                    ps.setString(2, student[1]);

                    ps.addBatch();
                }

                int[] updateCounts = ps.executeBatch();

                conn.commit();

                System.out.println(
                        updateCounts.length
                        + " batch operations completed."
                );
            }

        } catch (SQLException e) {

            if (conn != null) {
                try {
                    conn.rollback();

                    System.out.println(
                            "Batch failed. Changes rolled back."
                    );
                } catch (SQLException rollbackException) {
                    rollbackException.printStackTrace();
                }
            }

            e.printStackTrace();

        } finally {

            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}