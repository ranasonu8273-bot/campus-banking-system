package com.campusbank.dao;
import com.campusbank.db.Database;
import java.sql.*;
import java.util.Optional;
public class UserDao {
 public record User(long id,String fullName,String email,String passwordHash){}
 public Optional<User> findByEmail(String email)throws SQLException{
  String q="SELECT id,full_name,email,password_hash FROM users WHERE email=?";
  try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,email);try(ResultSet r=p.executeQuery()){if(r.next())return Optional.of(new User(r.getLong(1),r.getString(2),r.getString(3),r.getString(4)));}}
  return Optional.empty();
 }
}