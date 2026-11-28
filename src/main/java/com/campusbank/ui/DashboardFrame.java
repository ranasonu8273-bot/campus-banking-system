package com.campusbank.ui;
import com.campusbank.dao.*;
import com.campusbank.model.*;
import com.campusbank.service.BankingService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
public class DashboardFrame extends JFrame {
 private final UserDao.User user;private final BankingService service=new BankingService();private Account account;
 private final JLabel balance=new JLabel(),details=new JLabel();
 private final DefaultTableModel model=new DefaultTableModel(new String[]{"Date","Type","Amount ₹","Description"},0){public boolean isCellEditable(int r,int c){return false;}};
 public DashboardFrame(UserDao.User u){user=u;setTitle("Campus Banking | Dashboard");setSize(900,600);setMinimumSize(new Dimension(740,500));setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);build();refresh();}
 private void build(){JPanel root=new JPanel(new BorderLayout(15,15));root.setBackground(Ui.BG);root.setBorder(new EmptyBorder(22,25,22,25));setContentPane(root);
  JLabel welcome=new JLabel("Welcome, "+user.fullName());welcome.setFont(new Font("SansSerif",1,22));welcome.setForeground(Ui.NAVY);JButton out=new JButton("Log out");Ui.button(out);out.addActionListener(e->{new LoginFrame().setVisible(true);dispose();});JPanel top=new JPanel(new BorderLayout());top.setOpaque(false);top.add(welcome);top.add(out,BorderLayout.EAST);root.add(top,BorderLayout.NORTH);
  JPanel center=new JPanel(new BorderLayout(10,15));center.setOpaque(false);JPanel cards=new JPanel(new GridLayout(1,2,12,0));cards.setOpaque(false);cards.add(card("AVAILABLE BALANCE",balance));cards.add(card("ACCOUNT DETAILS",details));center.add(cards,BorderLayout.NORTH);
  JTable table=new JTable(model);table.setRowHeight(27);JPanel hist=new JPanel(new BorderLayout());hist.setOpaque(false);JLabel h=new JLabel("Recent transactions");h.setFont(new Font("SansSerif",1,17));hist.add(h,BorderLayout.NORTH);hist.add(new JScrollPane(table));center.add(hist);root.add(center);
  JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT));actions.setOpaque(false);add(actions,"Deposit",()->amount(true));add(actions,"Withdraw",()->amount(false));add(actions,"Transfer",this::transfer);add(actions,"Refresh",this::refresh);root.add(actions,BorderLayout.SOUTH);
 }
 private JPanel card(String title,JLabel value){JPanel p=new JPanel(new GridLayout(2,1,0,8));p.setBackground(Color.WHITE);p.setBorder(new EmptyBorder(16,18,16,18));JLabel h=new JLabel(title);h.setForeground(Color.GRAY);value.setFont(new Font("SansSerif",1,22));value.setForeground(Ui.NAVY);p.add(h);p.add(value);return p;}
 private void add(JPanel p,String label,Runnable r){JButton b=new JButton(label);Ui.button(b);b.addActionListener(e->r.run());p.add(b);}
 private void amount(boolean dep){String s=JOptionPane.showInputDialog(this,"Amount ₹");if(s==null)return;try{BigDecimal a=new BigDecimal(s.trim());if(dep)service.deposit(account.id(),a);else service.withdraw(account.id(),a);refresh();}catch(Exception e){Ui.msg(this,e.getMessage(),JOptionPane.ERROR_MESSAGE);}}
 private void transfer(){JTextField target=new JTextField(),amount=new JTextField();Object[] f={"Destination account number",target,"Amount ₹",amount};if(JOptionPane.showConfirmDialog(this,f,"Transfer",JOptionPane.OK_CANCEL_OPTION)!=JOptionPane.OK_OPTION)return;try{service.transfer(account.id(),target.getText(),new BigDecimal(amount.getText().trim()));refresh();}catch(Exception e){Ui.msg(this,e.getMessage(),JOptionPane.ERROR_MESSAGE);}}
 private void refresh(){try{account=service.getAccount(user.id());balance.setText("₹ "+account.balance());details.setText(account.accountType()+" • "+account.accountNumber());model.setRowCount(0);for(TransactionRecord t:new TransactionDao().recent(account.id()))model.addRow(new Object[]{t.createdAt().toString().replace('T',' '),t.type(),t.amount(),t.description()});}catch(Exception e){Ui.msg(this,e.getMessage(),JOptionPane.ERROR_MESSAGE);}}
}