
package bank.management.system;

import java.awt.*;
import java.awt.Image;
import javax.swing.*;
import java.util.*;
import java.awt.event.*;

/**
 *
 * @author singh
 */
public class Deposit extends JFrame implements ActionListener {
    JLabel image,text;
    JButton deposit,back;
    JTextField amount;
    String pinValue,email;
    
    Deposit(String pinValue,String email)
    {
        this.pinValue = pinValue;
        this.email = email;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        image = new JLabel(i3);
        image.setBounds(0,0,900,960);
        add(image);
        
        text = new JLabel("Please Enter the amount you need to Deposit");
        text.setBounds(170,320,700,20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,14));
        image.add(text);
        
        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,20));
        amount.setBounds(170, 370, 300, 30);
        image.add(amount);
        deposit = new JButton("Deposit");
        deposit.setBounds(360,515,150,30);
        deposit.addActionListener(this);
        image.add(deposit);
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
       if(ae.getSource() == deposit)
{
    String amt = amount.getText();

    if(amt.equals("")){
        JOptionPane.showMessageDialog(null,"Please enter amount");
        return;
    }
    try{
        Conn c = new Conn();

        Date date = new Date();

        String query = "insert into bank values('"+email+"','"+pinValue+"','"+date+"','Deposit','"+amt+"')";
        c.st.executeUpdate(query);

        JOptionPane.showMessageDialog(null,"Rs. "+amt+" Deposited Successfully");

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
        new Deposit("","");
    }
    
}
