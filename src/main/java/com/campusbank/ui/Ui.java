package com.campusbank.ui;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
public final class Ui {
 public static final Color NAVY=new Color(20,39,75),BLUE=new Color(43,105,220),BG=new Color(244,247,252);
 private Ui(){}
 public static void button(JButton b){b.setBackground(BLUE);b.setForeground(Color.WHITE);b.setFocusPainted(false);b.setBorder(new EmptyBorder(10,16,10,16));}
 public static JTextField field(){return new JTextField(22);}
 public static void msg(Component p,String m,int t){JOptionPane.showMessageDialog(p,m,"Campus Banking",t);}
}