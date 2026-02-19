
package bank.management.system;

/**
 *
 * @author singh
 */

import javax.swing.*;
import java.sql.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;

public class PinChange extends JFrame implements ActionListener {
    String pinValue,email;
    JLabel image,text,newtext,newretext;
    JButton change,back;
    JPasswordField nPin,nRepin;
    
    PinChange(String pinValue,String email){
               this.pinValue = pinValue;
               this.email = email;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        image = new JLabel(i3);
        image.setBounds(0,0,900,960);
        add(image);
        
        text = new JLabel("Change your PIN:");
        text.setBounds(170,320,700,20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,14));
        image.add(text);
        
        newtext = new JLabel("New PIN:");
        newtext.setBounds(170,370,100,20);
        newtext.setForeground(Color.WHITE);
        newtext.setFont(new Font("System",Font.BOLD,14));
        image.add(newtext);
        
        nPin = new JPasswordField();
        nPin.setFont(new Font("Raleway",Font.BOLD,20));
        nPin.setBounds(300, 370, 150, 30);
        image.add(nPin);
        
        newretext = new JLabel("Re-Enter PIN:");
        newretext.setBounds(170,410,100,20);
        newretext.setForeground(Color.WHITE);
        newretext.setFont(new Font("System",Font.BOLD,14));
        image.add(newretext);
        
        nRepin = new JPasswordField();
        nRepin.setFont(new Font("Raleway",Font.BOLD,20));
        nRepin.setBounds(300, 410, 150, 30);
        image.add(nRepin);
        
        change = new JButton("Change PIN");
        change.setBounds(360,515,150,30);
        change.addActionListener(this);
        image.add(change);
        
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
        if(ae.getSource() == change)
        {
            try{
                
                String newPin = nPin.getText();
                String rePin = nRepin.getText();
                
                if(newPin.equals(rePin))
                {
                if(!newPin.matches("\\d{4}")) {
                    JOptionPane.showMessageDialog(null, "PIN must be exactly 4 digits");
                    nPin.setText("");
                    nRepin.setText("");
                    return;
                }

                Conn conn = new Conn();

                String query = "UPDATE login SET pin = '" + newPin + "' WHERE email = '" + email + "'";
                String q2 = "UPDATE signup3 SET pin = '" + newPin + "' WHERE email = '" + email + "' and pin = '"+pinValue+"'";
                String q3 = "UPDATE bank SET pin = '" + newPin + "' WHERE email = '" + email + "' and pin = '"+pinValue+"'";


                int result = conn.st.executeUpdate(query);
                conn.st.executeUpdate(q2);
                conn.st.executeUpdate(q3);
                if(result > 0) {
                    JOptionPane.showMessageDialog(null, "PIN Changed Successfully");
                    nPin.setText("");
                    nRepin.setText("");

                    setVisible(false);
                    new transaction(newPin, email).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Error while updating PIN");
                }
            }
                else
                {
                    JOptionPane.showMessageDialog(null, "Both the pin don't match");
                    nPin.setText("");
                    nRepin.setText("");
                }
                
            }catch(Exception e)
            {
                System.out.println(e);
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
        new PinChange("","");
    }
}
