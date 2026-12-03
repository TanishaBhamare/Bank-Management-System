import java.sql.*;


public class DBConnection {
   
    Connection connection;
    Statement statement;

    public DBConnection() {
        try {
            // Establish connection
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/banksystem", 
                "root", 
                "root"
            );

            // Create statement
            statement = connection.createStatement();

            System.out.println("Database connected successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Optional: Getter methods
    public Connection getConnection() {
        return connection;
    }

    public Statement getStatement() {
        return statement;
    }
}
