package z05;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CallableTry {

    public static void main(String[] args) {

        String url =
                "jdbc:mysql://127.0.0.1:3306/test"
                + "?useSSL=false&allowPublicKeyRetrieval=true";

        String user = "root";
        String password = "root";

        // Calls the stored procedure created in MySQL
        String procedureCall = "{CALL insert_callable_student(?, ?)}";

        try (
            Connection conn =
                    DriverManager.getConnection(url, user, password);

            CallableStatement cs =
                    conn.prepareCall(procedureCall)
        ) {
            cs.setString(1, "Sourav");
            cs.setString(2, "Kolkata");

            cs.executeUpdate();

            System.out.println("Student inserted using CallableStatement.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
