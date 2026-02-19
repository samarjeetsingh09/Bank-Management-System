
package bank.management.system;

import java.awt.*;
import java.awt.Image;
import javax.swing.*;
import java.util.*;
import java.awt.event.*;
import java.sql.*;

/**
 *
 * @author singh
 */
public class Withdrawal extends JFrame implements ActionListener {
    JLabel image,text;
    JButton withdraw,back;
    JTextField amount;
    String pinValue,email;
    
    Withdrawal(String pinValue,String email)
    {
        this.pinValue = pinValue;
        this.email = email;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        image = new JLabel(i3);
        image.setBounds(0,0,900,960);
        add(image);
        
        text = new JLabel("Please Enter the amount you need to Withdraw");
        text.setBounds(170,320,700,20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,14));
        image.add(text);
        
        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,20));
        amount.setBounds(170, 370, 300, 30);
        image.add(amount);
        withdraw = new JButton("Withdraw");
        withdraw.setBounds(360,515,150,30);
        withdraw.addActionListener(this);
        image.add(withdraw);
        back = new JButton("Back");
        back.setBounds(360,549,150,30); 
        back.addActionListener(this);
        image.add(back);
       
        
        
          setLayout(null);
          setSize(900,900);
          setLocation(450,0);
          setUndecorated(true);
          setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent ae)
    {
       if(ae.getSource() == withdraw)
{
    String amt = amount.getText();

    if(amt.equals("")){
        JOptionPane.showMessageDialog(null,"Please enter amount");
        return;
    }
    try{
                    Conn c = new Conn();

                    // Step 1: current balance calculate karo
                    int balance = 0;

                    ResultSet rs = c.st.executeQuery("select * from bank where pin = '"+pinValue+"'");

                    while(rs.next()){
                        if(rs.getString("type").equals("Deposit")){
                            balance += Integer.parseInt(rs.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(rs.getString("amount"));
                        }
                    }

                    // Step 2: check sufficient balance
                    if(balance < Integer.parseInt(amt)){
                        JOptionPane.showMessageDialog(null,"Insufficient Balance: "+balance);
                        return;
                    }

                    // Step 3: insert withdraw entry
                    String query = "insert into bank values('"+email+"','"+pinValue+"',now(),'Withdraw','"+amt+"')";
                    c.st.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,"Rs "+amt+" Debited Successfully");

                    setVisible(false);
                    new transaction(pinValue,email).setVisible(true);

                } catch(Exception e){
                   e.printStackTrace();
    }
}

        else if(ae.getSource() == back)
        {
            setVisible(false);
            new transaction(pinValue,email).setVisible(true);
        }
    }
    public static void main()
    {
        new Withdrawal("","");
    }
    
}
