package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert {

	public static void main(String[] args) {
		String url = "jdbc:mysql://127.0.0.1:3306/test?useSSL=false&allowPublicKeyRetrieval=true";
		String user = "root";
		String password = "root";

		try {
			Connection conn = DriverManager.getConnection(url, user, password);

			String query = "INSERT INTO students(name, city) VALUES(?, ?)";

			PreparedStatement ps = conn.prepareStatement(query);

			ps.setString(1, "Sourav");
			ps.setString(2, "Kolkata");

			int rows = ps.executeUpdate();

			System.out.println(rows + " row inserted using PreparedStatement.");

			ps.close();
			conn.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}

//INSERT 
//Create
//UPDATE
//
//DELETE