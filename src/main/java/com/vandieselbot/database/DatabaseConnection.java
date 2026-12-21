package com.vandieselbot.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.vandieselbot.config.DatabaseConfig;

public class DatabaseConnection {
    public static Connection getConnect() throws SQLException{
        Connection dbconnection = DriverManager.getConnection(DatabaseConfig.URL, DatabaseConfig.User, DatabaseConfig.PASSWORD);
        return dbconnection;
    }
}
