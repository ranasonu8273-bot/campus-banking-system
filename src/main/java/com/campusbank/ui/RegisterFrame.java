package com.campusbank.ui;
import com.campusbank.service.BankingService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
public class RegisterFrame extends JFrame {
 private final JTextField name=Ui.field(),email=Ui.field();private final JPasswordField pass=new JPasswordField(22);private final JComboBox<String> type=new JComboBox<>(new String[]{"SAVINGS","CURRENT"});
 public RegisterFrame(){setTitle("Create account");setSize(460,460);setLocationRelativeTo(null);setDefaultCloseOperation(DISPOSE_ON_CLOSE);
  JPanel p=new JPanel(new GridLayout(9,1,0,6));p.setBorder(new EmptyBorder(24,40,24,40));p.setBackground(Ui.BG);setContentPane(p);
  p.add(new JLabel("Open your campus account"));p.add(new JLabel("Full name"));p.add(name);p.add(new JLabel("Email"));p.add(email);p.add(new JLabel("Password (6+ characters)"));p.add(pass);p.add(type);JButton b=new JButton("Create account");Ui.button(b);p.add(b);
  b.addActionListener(e->{try{new BankingService().register(name.getText(),email.getText(),new String(pass.getPassword()),(String)type.getSelectedItem());Ui.msg(this,"Account created. Opening demo balance: ₹1,000. Sign in now.",JOptionPane.INFORMATION_MESSAGE);new LoginFrame().setVisible(true);dispose();}catch(Exception x){Ui.msg(this,x.getMessage(),JOptionPane.ERROR_MESSAGE);}});
 }
}