package z07;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Basic {

    public static void main(String[] args) {

        String url =
                "jdbc:mysql://127.0.0.1:3306/test"
                + "?useSSL=false&allowPublicKeyRetrieval=true";

        String user = "root";
        String password = "root";

        String insertQuery =
                "INSERT INTO students(name, city) VALUES (?, ?)";

        String updateQuery =
                "UPDATE students SET city = ? WHERE id = ?";

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(
                    url,
                    user,
                    password
            );

            // Start manual transaction control
            conn.setAutoCommit(false);

            try (
                    PreparedStatement insertPs =
                            conn.prepareStatement(insertQuery);

                    PreparedStatement updatePs =
                            conn.prepareStatement(updateQuery)
            ) {
                // Operation 1: Insert student
                insertPs.setString(1, "Amit");
                insertPs.setString(2, "Delhi");

                int insertedRows = insertPs.executeUpdate();

                // Operation 2: Update existing student
                updatePs.setString(1, "Mumbai");
                updatePs.setInt(2, 5);

                int updatedRows = updatePs.executeUpdate();

                if (insertedRows == 1 && updatedRows == 1) {
                    conn.commit();

                    System.out.println(
                            "Transaction committed successfully."
                    );
                } else {
                    conn.rollback();

                    System.out.println(
                            "Transaction rolled back."
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error occurred. Rolling back transaction."
            );

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackException) {
                    rollbackException.printStackTrace();
                }
            }

            e.printStackTrace();

        } finally {

            if (conn != null) {
                try {
                    // Restore default behavior
                    conn.setAutoCommit(true);

                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}