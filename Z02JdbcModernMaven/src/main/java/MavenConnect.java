
import java.sql.Connection;
import java.sql.DriverManager;

public class MavenConnect {
    public static void main(String[] args) throws Exception {
        
        System.out.println("Connecting using the modern Maven setup...");
        
        // Modern URL layout with SSL disabled and time zone specified
        String url = "jdbc:mysql://127.0.0.1:3306/test?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "root";

        // With modern JDBC 4.0+ drivers, Class.forName() is entirely optional!
        // The DriverManager automatically finds the driver inside the Maven dependency jar.
        Connection conn = DriverManager.getConnection(url, user, password);
        
        if (conn != null) {
            System.out.println("🚀 Success! Connected seamlessly using Maven and the modern Connector/J driver!");
            conn.close();
            System.out.println("Connection closed safely.");
        }
    }
}

//1. Add Driver JAR to Classpath / Maven (The code implementation exists)
//│
//▼
//2. DriverManager (Finds the driver and opens the pipeline)
//│
//▼
//3. Connection (The live network pipeline is now open)
//│
//▼
//4. Statement (Created FROM the connection to carry your SQL)
//│
//▼
//5. ResultSet (The tabular data returned from the database)