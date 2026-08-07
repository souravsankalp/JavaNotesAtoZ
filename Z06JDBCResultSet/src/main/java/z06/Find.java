package z06;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Find {

    public static void main(String[] args) {

        String url =
                "jdbc:mysql://127.0.0.1:3306/test"
                + "?useSSL=false&allowPublicKeyRetrieval=true";

        String user = "root";
        String password = "root";

        String query =
                "SELECT id, name, city "
                + "FROM students "
                + "WHERE city = ?";

        try (
                Connection conn =
                        DriverManager.getConnection(url, user, password);

                PreparedStatement ps =
                        conn.prepareStatement(query)
        ) {
            ps.setString(1, "BBSR");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String city = rs.getString("city");

                    System.out.println(
                            id + " | " + name + " | " + city
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}