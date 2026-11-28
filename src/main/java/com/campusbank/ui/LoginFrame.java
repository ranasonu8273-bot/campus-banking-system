package com.campusbank.ui;
import com.campusbank.dao.UserDao;
import com.campusbank.service.BankingService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
public class LoginFrame extends JFrame {
 private final JTextField email=Ui.field();private final JPasswordField password=new JPasswordField(22);
 public LoginFrame(){setTitle("Campus Banking | Login");setSize(460,400);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
  JPanel root=new JPanel(new BorderLayout());root.setBackground(Ui.BG);root.setBorder(new EmptyBorder(30,40,30,40));setContentPane(root);
  JLabel title=new JLabel("CAMPUS BANKING",SwingConstants.CENTER);title.setFont(new Font("SansSerif",1,25));title.setForeground(Ui.NAVY);root.add(title,BorderLayout.NORTH);
  JPanel f=new JPanel(new GridLayout(5,1,0,8));f.setOpaque(false);f.add(new JLabel("Email"));f.add(email);f.add(new JLabel("Password"));f.add(password);JButton login=new JButton("Sign in");Ui.button(login);f.add(login);root.add(f,BorderLayout.CENTER);
  JButton reg=new JButton("Create account");reg.setContentAreaFilled(false);root.add(reg,BorderLayout.SOUTH);
  login.addActionListener(e->login());password.addActionListener(e->login());reg.addActionListener(e->{new RegisterFrame().setVisible(true);dispose();});
 }
 private void login(){try{UserDao.User u=new BankingService().login(email.getText(),new String(password.getPassword()));new DashboardFrame(u).setVisible(true);dispose();}catch(Exception e){Ui.msg(this,e.getMessage(),JOptionPane.ERROR_MESSAGE);}}
}