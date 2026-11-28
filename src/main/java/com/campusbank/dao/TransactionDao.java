package com.campusbank.dao;
import com.campusbank.db.Database;
import com.campusbank.model.TransactionRecord;
import java.sql.*;
import java.util.*;
public class TransactionDao {
 public List<TransactionRecord> recent(long id)throws SQLException{
  List<TransactionRecord> out=new ArrayList<>(); String q="SELECT id,transaction_type,amount,description,created_at FROM transactions WHERE account_id=? ORDER BY created_at DESC LIMIT 100";
  try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setLong(1,id);try(ResultSet r=p.executeQuery()){while(r.next())out.add(new TransactionRecord(r.getLong(1),r.getString(2),r.getBigDecimal(3),r.getString(4),r.getTimestamp(5).toLocalDateTime()));}}
  return out;
 }
}