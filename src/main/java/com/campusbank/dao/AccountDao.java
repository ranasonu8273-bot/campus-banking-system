package com.campusbank.dao;
import com.campusbank.db.Database;
import com.campusbank.model.Account;
import java.sql.*;
import java.math.BigDecimal;
import java.util.Optional;
public class AccountDao {
 public Optional<Account> findByUser(long uid)throws SQLException{
  String q="SELECT id,account_number,account_type,balance FROM accounts WHERE user_id=? AND status='ACTIVE'";
  try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setLong(1,uid);try(ResultSet r=p.executeQuery()){if(r.next())return Optional.of(new Account(r.getLong(1),r.getString(2),r.getString(3),r.getBigDecimal(4)));}}
  return Optional.empty();
 }
}