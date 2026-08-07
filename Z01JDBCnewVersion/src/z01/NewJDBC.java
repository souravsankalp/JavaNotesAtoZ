package z01;

import java.sql.Connection;
import java.sql.DriverManager;

public class NewJDBC {
    public static void main(String[] args) throws Exception {
        
        // 1. NEW DRIVER CLASS: Notice the '.cj.' added in the middle
        String driverClass = "com.mysql.cj.jdbc.Driver"; 
        
        System.out.println("Loading modern JDBC J driver...");
        Class.forName(driverClass);
        System.out.println("Modern driver loaded successfully!");

        System.out.println("Connecting to database...");
        
        // 2. MODERN CONNECTION URL
        // Modern MySQL server connections require setting the serverTimezone to avoid connection crashes
        String url = "jdbc:mysql://127.0.0.1:3306/test?useSSL=false&serverTimezone=UTC";
        
        Connection conn = DriverManager.getConnection(url, "root", "root");
        
        if (conn != null) {
            System.out.println("🎉 Success! Connected using the brand new MySQL Connector/J driver!");
            conn.close(); 
            System.out.println("Connection closed safely.");
        }
    }
}