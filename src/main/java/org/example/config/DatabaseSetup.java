package org.example.config;

import org.example.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {
    public static void initializeDataBase() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                "   id INTEGER PRIMARY KEY," +
                "   name TEXT NOT NULL," +
                "   email TEXT NOT NULL," +
                "   password TEXT NOT NULL" +
                ")";
        try(Connection connection = ConnectionFactory.getConnection()){
            Statement statement = connection.createStatement();
            statement.execute(sql);
            System.out.println("Table Created!");
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }
    }
}
