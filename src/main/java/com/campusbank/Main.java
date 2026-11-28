package com.campusbank;
import com.campusbank.db.Database;
import com.campusbank.ui.LoginFrame;
import javax.swing.*;
public class Main {
 public static void main(String[] args) {
  SwingUtilities.invokeLater(() -> {
   try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); Database.testConnection(); new LoginFrame().setVisible(true); }
   catch(Exception e) { JOptionPane.showMessageDialog(null,"MySQL connection failed. Run database/schema.sql and check DB credentials.\n"+e.getMessage(),"Connection error",JOptionPane.ERROR_MESSAGE); }
  });
 }
}