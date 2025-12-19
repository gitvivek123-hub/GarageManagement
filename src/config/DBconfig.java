package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconfig {
    private static final String url="jdbc:postgresql://localhost:5432/Garage";
    private static final String user="postgres";
    private static final String password="123";
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,user,password);
    }
}
