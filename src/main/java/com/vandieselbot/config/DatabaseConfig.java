package com.vandieselbot.config;

public class DatabaseConfig {
    public static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    public static final String User = "postgres";
    public static final String PASSWORD = System.getenv("DB_PASSWORD");
}
