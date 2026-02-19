
package bank.management.system;

/**
 *
 * @author singh
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class FastCash extends JFrame implements ActionListener {
    
    JButton b1,b2,b3,b4,b5,b6,b7;
    JLabel image,text;
    String pinValue,email;
    FastCash(String pinValue,String email)
    {
        this.pinValue = pinValue;
        this.email = email;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        image = new JLabel(i3);
        image.setBounds(0,0,900,960);
        add(image);
        
        text = new JLabel("Select Withdrawl Amount");
        text.setBounds(235,320,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
        
        
        b1 = new JButton("Rs 100");
        b2 = new JButton("Rs 500");
        b3 = new JButton("Rs 1000");
        b4 = new JButton("Rs 2000");
        b5 = new JButton("Rs 5000");
        b6 = new JButton("Rs 10000");
        b7 = new JButton("Back");
        
        b1.setBounds(160,447,150,30);
        image.add(b1);
        
        b2.setBounds(360,447,150,30);
        image.add(b2);
        
        b3.setBounds(160,481,150,30);
        image.add(b3);
        
        b4.setBounds(360,481,150,30);
        image.add(b4);
        
        b5.setBounds(160,515,150,30);
        image.add(b5);
        
        b6.setBounds(360,515,150,30);
        image.add(b6);
        
        b7.setBounds(360,549,150,30);
        image.add(b7);
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        
        
          setLayout(null);
          setSize(900,900);
          setLocation(450,0);
          setUndecorated(true);
          setVisible(true);
    }
     public void actionPerformed(ActionEvent ae){
           if(ae.getSource() == b7)
           { 
                 setVisible(false);
                 new transaction(pinValue,email).setVisible(true);
            }
           else
            {
                String amount = "";

                if(ae.getSource() == b1) amount = "100";
                else if(ae.getSource() == b2) amount = "500";
                else if(ae.getSource() == b3) amount = "1000";
                else if(ae.getSource() == b4) amount = "2000";
                else if(ae.getSource() == b5) amount = "5000";
                else if(ae.getSource() == b6) amount = "10000";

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
                    if(balance < Integer.parseInt(amount)){
                        JOptionPane.showMessageDialog(null,"Insufficient Balance: "+balance);
                        return;
                    }

                    // Step 3: insert withdraw entry
                    String query = "insert into bank values('"+email+"','"+pinValue+"',now(),'Withdraw','"+amount+"')";
                    c.st.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,"Rs "+amount+" Debited Successfully");

                    setVisible(false);
                    new transaction(pinValue,email).setVisible(true);

                } catch(Exception e){
                    e.printStackTrace();
                }
            }

        }
     public static void main()
     {
         new FastCash("","");
     }
}
