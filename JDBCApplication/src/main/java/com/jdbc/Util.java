package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Util {
    public void loadDriver() throws ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
    }
    public Connection establishConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "root";
        String password = "your_password";
        return DriverManager.getConnection(url, username, password);
    }
    public void closeResources(Connection connection, Statement statement) throws SQLException {
        connection.close();
        statement.close();
    }
}
