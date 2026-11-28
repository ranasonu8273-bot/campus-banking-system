package com.campusbank.db;
import java.sql.*;
public final class Database {
 private static final String URL=System.getenv().getOrDefault("CAMPUS_DB_URL","jdbc:mysql://localhost:3306/campus_banking?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
 private static final String USER=System.getenv().getOrDefault("CAMPUS_DB_USER","root");
 private static final String PASS=System.getenv().getOrDefault("CAMPUS_DB_PASSWORD","root");
 private Database(){}
 public static Connection getConnection() throws SQLException { return DriverManager.getConnection(URL,USER,PASS); }
 public static void testConnection() throws SQLException { try(Connection c=getConnection()){} }
}