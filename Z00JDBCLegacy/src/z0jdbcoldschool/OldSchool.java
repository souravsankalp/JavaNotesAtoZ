package z0jdbcoldschool;

import java.sql.Connection;
import java.sql.DriverManager;

public class OldSchool {
    // We declare the exceptions on the method signature instead of using try-catch
    public static void main(String[] args) throws Exception {
        
        // LEGACY WAY: Explicitly register the old driver string
     //   String driverClass = "com.mysql.jdbc.Driver"; 
        
        // Connection parameters - Added ?useSSL=false to stop the warning text
        String url = "jdbc:mysql://localhost:3306/test?useSSL=false&allowPublicKeyRetrieval=true";
        String user = "root";
        String password = "root";
        //Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/test?useSSL=false", "root", "root");

        System.out.println("Loading legacy driver...");
      //  Class.forName(driverClass);
        System.out.println("Driver loaded successfully!");

        System.out.println("Connecting to database via DriverManager...");
        Connection conn = DriverManager.getConnection(url, user, password);
        
        if (conn != null) {
            System.out.println("🎉 Success! Connected the old-school way without Maven!");
            conn.close(); // Clean up the connection
            System.out.println("Connection closed safely.");
        }
    }
}

//import java.sql.Connection;
//
//import java.sql.DriverManager;
//
//import java.sql.SQLException;
//
//
//
//
//public class OldSchool {
//
//public static void main(String[] args) {
//
////LEGACY WAY: We must explicitly register the old driver string
//
//String driverClass = "com.mysql.jdbc.Driver";
//
////Connection parameters
//
//String url = "jdbc:mysql://localhost:3306/test";
//
//String user = "root";
//
//String password = "root";
//
//
//try {
//
//System.out.println("Loading legacy driver...");
//
////This line tells the JVM to find and execute the static block of the MySQL driver class
//
//Class.forName(driverClass);
//
//System.out.println("Driver loaded successfully!");
//
//
//System.out.println("Connecting to database via DriverManager...");
//
//Connection conn = DriverManager.getConnection(url, user, password);
//
//if (conn != null) {
//
//System.out.println("🎉 Success! Connected the old-school way without Maven!");
//
//conn.close(); // Clean up the connection
//
//}
//
//} catch (ClassNotFoundException e) {
//
//System.err.println("❌ Could not find the JAR file in the Build Path!");
//
//e.printStackTrace();
//
//} catch (SQLException e) {
//
//System.err.println("❌ Connection failed! Make sure MySQL server is running and your credentials are correct.");
//
//e.printStackTrace();
//
//}
//
//}
//
//} 