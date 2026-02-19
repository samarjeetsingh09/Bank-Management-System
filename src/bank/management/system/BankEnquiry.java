
package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.ImageIcon;
import javax.swing.*;



public class BankEnquiry extends JFrame implements ActionListener {
    String pinValue,email;
    JLabel image,text;
    JButton back;
    
    BankEnquiry(String pinValue,String email){
     this.pinValue = pinValue;
     this.email = email;
        
     ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        image = new JLabel(i3);
        image.setBounds(0,0,900,960);
        add(image);
        try{
                    Conn c = new Conn();

                    // Step 1: current balance calculate karo
                    int balance = 0;

                    ResultSet rs = c.st.executeQuery("select * from bank where pin = '"+pinValue+"' and email = '"+email+"'");

                    while(rs.next()){
                        if(rs.getString("type").equals("Deposit")){
                            balance += Integer.parseInt(rs.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(rs.getString("amount"));
                        }
                    }
                    text = new JLabel("Your Current Balance is: "+balance);
                    text.setBounds(170,400,700,20);
                    text.setForeground(Color.WHITE);
                    text.setFont(new Font("System",Font.BOLD,14));
                    image.add(text);
                    
        }catch(Exception e)
        {
            System.out.println(e);
        }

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
        if(ae.getSource() == back)
        {
            setVisible(false);
            new transaction(pinValue,email).setVisible(true);
        }
      }
        
    public static void main(){
        new BankEnquiry("","");
    }
}
