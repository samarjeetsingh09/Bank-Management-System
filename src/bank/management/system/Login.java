
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*; //to import action Listener
import java.sql.*;

public class Login extends JFrame implements ActionListener{
    JButton login,clear,signUp;
    JTextField cardText;
    JPasswordField pinText;
    
    Login()
    {
        setTitle("ATM");
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));//to take the image from the data
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);//to resize the image
        ImageIcon i3 = new ImageIcon(i2);//frame only support the ImageIcon
        JLabel label = new JLabel(i3);//to show the image on the frame
        label.setBounds(70,10,100,100);//set the position of the image in the frame
        add(label);
        
        //yha se ad hm welcome to ATM text pr work kr rhe hai 
        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward",Font.BOLD, 38));
        text.setBounds(200, 40, 400, 40); //setting the position
        add(text);//adding the text to the frame
        
            
         //card number text
         //yha se ad hm welcome to ATM text pr work kr rhe hai 
        JLabel cardNo = new JLabel("Card Number:");
        cardNo.setFont(new Font("Raleway",Font.BOLD, 28));
        cardNo.setBounds(120, 150, 250, 30); //setting the position
        add(cardNo);//adding the text to the frame
        cardText = new JTextField();//taking input textfield
        cardText.setBounds(350,150,250,30);
        cardText.setFont(new Font("Arial",Font.BOLD,14));
        add(cardText);
        
        
         //pin number text
        JLabel pin = new JLabel("Pin:");
        pin.setFont(new Font("Raleway",Font.BOLD, 28));
        pin.setBounds(120, 220, 250, 30); //setting the position
        add(pin);//adding the text to the frame
        pinText = new JPasswordField();//taking input pin
        pinText.setBounds(350,220,250,30);
        pinText.setFont(new Font("Arial",Font.BOLD,14));
        add(pinText);
        
        login = new JButton("Sign In");
        login.setBounds(350,300,100,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
        clear = new JButton("Clear");
        clear.setBounds(500,300,100,30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);
        
        signUp = new JButton("Sign Up");
        signUp.setBounds(350,350,250,30);
        signUp.setBackground(Color.BLACK);
        signUp.setForeground(Color.WHITE);
        signUp.addActionListener(this);
        add(signUp);
        
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(800,580);
        setVisible(true);
        setLocation(400,200);
        
        
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == clear)
        {
            cardText.setText("");//clearing the card text field
            pinText.setText("");
        }
        else if(ae.getSource() == login)
        {
            Conn con = new Conn();
            String cardValue = cardText.getText();
            String pinValue = pinText.getText();
            
            String Query = "Select * from login where cardNumber = '"+cardValue+"' and pin = '"+pinValue+"'";
            try{
               ResultSet rs = con.st.executeQuery(Query);
               if(rs.next())//if rs me kuch data hai tou 
               {
                   String email = rs.getString("email");
                   setVisible(false);
                   new transaction(pinValue,email).setVisible(true);
               }
               else
               {
                   JOptionPane.showMessageDialog(null,"Incorrect card number or Pin");
               }
            }catch(Exception e)
            {
                System.out.println(e);
            }
            
            
        }
        else if(ae.getSource() == signUp)
        {
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }
    public static void main(String args[])
    {
        new Login();
    }
}
