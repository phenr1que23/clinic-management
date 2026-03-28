package org.example.util;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
   private static final String URL = "jdbc:sqlite:./clinic-management/data/database.db";
    public static Connection getConnection() throws SQLException{
       return DriverManager.getConnection(URL);
    }

}
