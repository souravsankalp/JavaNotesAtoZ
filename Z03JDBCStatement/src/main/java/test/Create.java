package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Create {

	public static void main(String[] args) {
		String url = "jdbc:mysql://127.0.0.1:3306/test?useSSL=false&allowPublicKeyRetrieval=true";
		String user = "root";
		String password = "root";

		try {
			Connection conn = DriverManager.getConnection(url, user, password);

			Statement stmt = conn.createStatement();

			String sql = "CREATE TABLE students ("
					+ "id INT PRIMARY KEY AUTO_INCREMENT, "
					+ "name VARCHAR(50), "
					+ "city VARCHAR(50)"
					+ ")";

			stmt.executeUpdate(sql);

			System.out.println("Table created successfully.");

			stmt.close();
			conn.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}