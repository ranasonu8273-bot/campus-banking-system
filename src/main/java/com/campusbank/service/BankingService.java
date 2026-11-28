package com.campusbank.service;
import com.campusbank.dao.*;
import com.campusbank.db.Database;
import com.campusbank.model.Account;
import java.math.BigDecimal;
import java.security.*;
import java.util.*;
import java.sql.*;
public class BankingService {
 private final UserDao users=new UserDao(); private final AccountDao accounts=new AccountDao();
 private String hash(String password)throws Exception { byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);MessageDigest d=MessageDigest.getInstance("SHA-256");d.update(salt);return Base64.getEncoder().encodeToString(salt)+":"+Base64.getEncoder().encodeToString(d.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8))); }
 private boolean verify(String password,String stored)throws Exception {String[] a=stored.split(":");byte[] salt=Base64.getDecoder().decode(a[0]);MessageDigest d=MessageDigest.getInstance("SHA-256");d.update(salt);return MessageDigest.isEqual(Base64.getDecoder().decode(a[1]),d.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8)));}
 public void register(String name,String email,String password,String type)throws Exception{
  if(name.isBlank()||email.isBlank()||password.length()<6)throw new IllegalArgumentException("Enter all details; password must contain at least 6 characters.");
  if(users.findByEmail(email.toLowerCase()).isPresent())throw new IllegalArgumentException("Email already registered.");
  try(Connection c=Database.getConnection()){c.setAutoCommit(false);try{
   long id;try(PreparedStatement p=c.prepareStatement("INSERT INTO users(full_name,email,password_hash) VALUES(?,?,?)",Statement.RETURN_GENERATED_KEYS)){p.setString(1,name.trim());p.setString(2,email.trim().toLowerCase());p.setString(3,hash(password));p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){r.next();id=r.getLong(1);}}
   try(PreparedStatement p=c.prepareStatement("INSERT INTO accounts(user_id,account_number,account_type,balance) VALUES(?,?,?,?)")){p.setLong(1,id);p.setString(2,"CB"+System.currentTimeMillis());p.setString(3,type);p.setBigDecimal(4,new BigDecimal("1000.00"));p.executeUpdate();}c.commit();
  }catch(Exception e){c.rollback();throw e;}}
 }
 public UserDao.User login(String email,String password)throws Exception {UserDao.User u=users.findByEmail(email.trim().toLowerCase()).orElseThrow(()->new IllegalArgumentException("Invalid email or password."));if(!verify(password,u.passwordHash()))throw new IllegalArgumentException("Invalid email or password.");return u;}
 public Account getAccount(long id)throws Exception{return accounts.findByUser(id).orElseThrow(()->new IllegalStateException("Account not found."));}
 public void deposit(long id,BigDecimal amount)throws Exception{change(id,amount,"DEPOSIT");}
 public void withdraw(long id,BigDecimal amount)throws Exception{change(id,amount.negate(),"WITHDRAWAL");}
 private void change(long id,BigDecimal delta,String type)throws Exception{
  if(delta.abs().compareTo(BigDecimal.ZERO)<=0||delta.scale()>2)throw new IllegalArgumentException("Enter a positive amount with at most 2 decimals.");
  try(Connection c=Database.getConnection()){c.setAutoCommit(false);try{BigDecimal b;try(PreparedStatement p=c.prepareStatement("SELECT balance FROM accounts WHERE id=? FOR UPDATE")){p.setLong(1,id);try(ResultSet r=p.executeQuery()){if(!r.next())throw new IllegalArgumentException("Account not found.");b=r.getBigDecimal(1);}}
   BigDecimal n=b.add(delta);if(n.signum()<0)throw new IllegalArgumentException("Insufficient balance.");
   try(PreparedStatement p=c.prepareStatement("UPDATE accounts SET balance=? WHERE id=?")){p.setBigDecimal(1,n);p.setLong(2,id);p.executeUpdate();}
   try(PreparedStatement p=c.prepareStatement("INSERT INTO transactions(account_id,transaction_type,amount,description) VALUES(?,?,?,?)")){p.setLong(1,id);p.setString(2,type);p.setBigDecimal(3,delta.abs());p.setString(4,type.equals("DEPOSIT")?"Cash deposit":"Cash withdrawal");p.executeUpdate();}c.commit();
  }catch(Exception e){c.rollback();throw e;}}
 }
 public void transfer(long from,String target,BigDecimal amount)throws Exception{
  if(amount.signum()<=0||amount.scale()>2)throw new IllegalArgumentException("Invalid transfer amount.");
  try(Connection c=Database.getConnection()){c.setAutoCommit(false);try{long to;try(PreparedStatement p=c.prepareStatement("SELECT id FROM accounts WHERE account_number=? AND status='ACTIVE'")){p.setString(1,target.trim());try(ResultSet r=p.executeQuery()){if(!r.next())throw new IllegalArgumentException("Destination account not found.");to=r.getLong(1);}}
   if(from==to)throw new IllegalArgumentException("Cannot transfer to the same account.");
   BigDecimal b;try(PreparedStatement p=c.prepareStatement("SELECT balance FROM accounts WHERE id=? FOR UPDATE")){p.setLong(1,from);try(ResultSet r=p.executeQuery()){r.next();b=r.getBigDecimal(1);}}
   if(b.compareTo(amount)<0)throw new IllegalArgumentException("Insufficient balance.");
   try(PreparedStatement p=c.prepareStatement("UPDATE accounts SET balance=balance-? WHERE id=?")){p.setBigDecimal(1,amount);p.setLong(2,from);p.executeUpdate();}
   try(PreparedStatement p=c.prepareStatement("UPDATE accounts SET balance=balance+? WHERE id=?")){p.setBigDecimal(1,amount);p.setLong(2,to);p.executeUpdate();}
   try(PreparedStatement p=c.prepareStatement("INSERT INTO transactions(account_id,transaction_type,amount,description) VALUES(?,?,?,?)")){p.setLong(1,from);p.setString(2,"TRANSFER_OUT");p.setBigDecimal(3,amount);p.setString(4,"Transfer to "+target);p.executeUpdate();p.setLong(1,to);p.setString(2,"TRANSFER_IN");p.setBigDecimal(3,amount);p.setString(4,"Transfer received");p.executeUpdate();}c.commit();
  }catch(Exception e){c.rollback();throw e;}}
 }
}