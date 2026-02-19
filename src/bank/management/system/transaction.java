
package bank.management.system;

/**
 *
 * @author singh
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class transaction extends JFrame implements ActionListener {
    
    JButton b1,b2,b3,b4,b5,b6,b7;
    JLabel image,text;
    String pinValue,email;
    transaction(String pinValue,String email)
    {
        this.pinValue = pinValue;
        this.email = email;
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        image = new JLabel(i3);
        image.setBounds(0,0,900,960);
        add(image);
        
        text = new JLabel("Please select your Transaction");
        text.setBounds(215,320,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
        
        
        b1 = new JButton("DEPOSIT");
        b2 = new JButton("CASH WITHDRAWL");
        b3 = new JButton("FAST CASH");
        b4 = new JButton("MINI STATEMENT");
        b5 = new JButton("PIN CHANGE");
        b6 = new JButton("BALANCE ENQUIRY");
        b7 = new JButton("EXIT");
        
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
    @Override
     public void actionPerformed(ActionEvent ae){
           if(ae.getSource()==b7)
           { 
            System.exit(0);
            }
            else if(ae.getSource() == b1)
            {
             setVisible(false);
             new Deposit(pinValue,email).setVisible(true);
            }
            else if(ae.getSource() == b2)
            {
             setVisible(false);
             new Withdrawal(pinValue,email).setVisible(true);
            }
           else if(ae.getSource() == b3)
            {
             setVisible(false);
             new FastCash(pinValue,email).setVisible(true);
            }
           else if(ae.getSource() == b5)
           {
              setVisible(false);
             new PinChange(pinValue,email).setVisible(true);
           }
            else if(ae.getSource() == b6)
           {
              setVisible(false);
             new BankEnquiry(pinValue,email).setVisible(true);
           }
            else if(ae.getSource() == b4)
            {
                setVisible(false);
                new BankStatement(pinValue,email).setVisible(true);
            }
        }
     public static void main()
     {
         new transaction("","");
     }
}
