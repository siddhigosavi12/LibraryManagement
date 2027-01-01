
package librarymanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String password = System.getenv("LIBRARY_DB_PASSWORD");

            if (password == null || password.isEmpty()) {
                throw new SQLException(
                    "Database password environment variable not set!"
                );
            }

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library",
                    "root",
                    password
            );

            System.out.println("Database Connected Successfully!");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return con;
    }
}
