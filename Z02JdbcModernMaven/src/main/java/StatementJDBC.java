

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class StatementJDBC {

	public static void main(String[] args) {
		String url = "jdbc:mysql://127.0.0.1:3306/test?useSSL=false&allowPublicKeyRetrieval=true";
		String user = "root";
		String password = "root";

		try (Connection conn = DriverManager.getConnection(url, user, password)) {
			System.out.println("Connection created successfully.");
			System.out.println("Database product: " + conn.getMetaData().getDatabaseProductName());
			System.out.println("Database version: " + conn.getMetaData().getDatabaseProductVersion());
			System.out.println("DB details: "+conn.getMetaData().getMaxTablesInSelect());
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			e.printStackTrace();
		}
	}
}
