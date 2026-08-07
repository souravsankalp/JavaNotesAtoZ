package z08;

import java.sql.BatchUpdateException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;

public class Basic {

    public static void main(String[] args) {

        String url =
                "jdbc:mysql://127.0.0.1:3306/test"
                + "?useSSL=false&allowPublicKeyRetrieval=true";

        String user = "root";
        String password = "root";

        String query =
                "INSERT INTO students(name, city) VALUES (?, ?)";

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(
                    url,
                    user,
                    password
            );

            conn.setAutoCommit(false);

            try (
                    PreparedStatement ps =
                            conn.prepareStatement(query)
            ) {
                ps.setString(1, "Amit");
                ps.setString(2, "Delhi");
                ps.addBatch();

                ps.setString(1, "Rahul");
                ps.setString(2, "Mumbai");
                ps.addBatch();

                ps.setString(1, "Priya");
                ps.setString(2, "Pune");
                ps.addBatch();

                int[] results = ps.executeBatch();

                conn.commit();

                System.out.println(
                        "Batch committed successfully."
                );

                System.out.println(
                        Arrays.toString(results)
                );
            }

        } catch (BatchUpdateException e) {

            System.out.println(
                    "A batch operation failed."
            );

            if (conn != null) {
                try {
                    conn.rollback();

                    System.out.println(
                            "Transaction rolled back."
                    );
                } catch (SQLException rollbackException) {
                    rollbackException.printStackTrace();
                }
            }

            System.out.println(
                    "Completed update counts: "
                    + Arrays.toString(e.getUpdateCounts())
            );

            e.printStackTrace();

        } catch (SQLException e) {

            if (conn != null) {
                try {
                    conn.rollback();

                    System.out.println(
                            "Transaction rolled back."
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