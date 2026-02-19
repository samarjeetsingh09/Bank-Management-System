
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignUpThree extends JFrame implements ActionListener{
    
    JLabel title,accType,card,cardNumber,pin,pinNumber,cardDetails,pinDetails;
    JLabel services;
    JCheckBox s1,s2,s3,s4,s5,s6,declare;
    JRadioButton acc1,acc2,acc3,acc4;
    JButton submit,cancel;
    ButtonGroup accGrp;
    String email;
    
    SignUpThree(String email){
        this.email = email;
        setLayout(null);
        setTitle("Account Details:");   
        
        title = new JLabel("Page 3: Account Details");
        title.setFont(new Font("Raleway",Font.BOLD,28));
        title.setBounds(280,40,400,40);
        add(title);
        //Account type
        { 
        accType = new JLabel("Account Type:");
        accType.setFont(new Font("Raleway",Font.BOLD,22));
        accType.setBounds(100,140,200,30);
        add(accType);
        
        acc1 = new JRadioButton("Saving Account");
        acc1.setFont(new Font("Raleway",Font.BOLD,16));
        acc1.setBackground(Color.WHITE);
        acc1.setBounds(100,180,200,20);
        add(acc1);
        
        acc2 = new JRadioButton("Current Account");
        acc2.setFont(new Font("Raleway",Font.BOLD,16));
        acc2.setBackground(Color.WHITE);
        acc2.setBounds(400,180,200,20);
        add(acc2);
        
        acc3 = new JRadioButton("Fixed Deposit Account");
        acc3.setFont(new Font("Raleway",Font.BOLD,16));
        acc3.setBackground(Color.WHITE);
        acc3.setBounds(100,210,200,20);
        add(acc3);
        
        acc4 = new JRadioButton("Recurring Account");
        acc4.setFont(new Font("Raleway",Font.BOLD,16));
        acc4.setBackground(Color.WHITE);
        acc4.setBounds(400,210,200,20);
        add(acc4);
        
        accGrp = new ButtonGroup();
        accGrp.add(acc1);
        accGrp.add(acc2);
        accGrp.add(acc3);
        accGrp.add(acc4);
        }
        
        //card details
        { card = new JLabel("Card Number:");
        card.setFont(new Font("Raleway",Font.BOLD,22));
        card.setBounds(100,260,200,30);
        add(card);
        
        cardNumber = new JLabel("XXXX-XXXX-XXXX-1993");
        cardNumber.setFont(new Font("Raleway",Font.BOLD,22));
        cardNumber.setBounds(400,260,250,30);
        add(cardNumber);
        
        cardDetails = new JLabel("Your 16 Digit Card Number Look Like:");
        cardDetails.setFont(new Font("Raleway",Font.BOLD,12));
        cardDetails.setBounds(100,285,250,20);
        add(cardDetails);  
        }
        
        //pin details
        {
        pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway",Font.BOLD,22));
        pin.setBounds(100,330,200,30);
        add(pin);
        
        pinNumber = new JLabel("XXXX");
        pinNumber.setFont(new Font("Raleway",Font.BOLD,22));
        pinNumber.setBounds(400,330,200,30);
        add(pinNumber);
        
        pinDetails = new JLabel("Your pin Look Like:");
        pinDetails.setFont(new Font("Raleway",Font.BOLD,12));
        pinDetails.setBounds(100,355,250,20);
        add(pinDetails);  
        }
        
        //Services Required
        { 
        services = new JLabel("Services Required:");
        services.setFont(new Font("Raleway",Font.BOLD,22));
        services.setBounds(100,400,200,30);
        add(services);
        
        s1 = new JCheckBox("ATM CARD");
        s1.setFont(new Font("Raleway",Font.BOLD,16));
        s1.setBackground(Color.WHITE);
        s1.setBounds(100,440,200,30);
        add(s1);
        
        s2 = new JCheckBox("Internet Banking");
        s2.setFont(new Font("Raleway",Font.BOLD,16));
        s2.setBackground(Color.WHITE);
        s2.setBounds(400,440,200,30);
        add(s2);
        
        s3 = new JCheckBox("Mobile Banking");
        s3.setFont(new Font("Raleway",Font.BOLD,16));
        s3.setBackground(Color.WHITE);
        s3.setBounds(100,490,200,30);
        add(s3);
        
        s4 = new JCheckBox("Email & SMS Alerts");
        s4.setFont(new Font("Raleway",Font.BOLD,16));
        s4.setBackground(Color.WHITE);
        s4.setBounds(400,490,200,30);
        add(s4);
        
        s5 = new JCheckBox("Cheque Book");
        s5.setFont(new Font("Raleway",Font.BOLD,16));
        s5.setBackground(Color.WHITE);
        s5.setBounds(100,540,200,30);
        add(s5);
        
        s6 = new JCheckBox("E-Statement");
        s6.setFont(new Font("Raleway",Font.BOLD,16));
        s6.setBackground(Color.WHITE);
        s6.setBounds(400,540,200,30);
        add(s6);
    
        }
        
        //declaration
        {
            declare = new JCheckBox("I hereby declares that the above entered details are correct to the best of my knowledge.");
            declare.setFont(new Font("Raleway",Font.BOLD,12));
            declare.setBackground(Color.WHITE);
            declare.setBounds(100,610,700,30);
            add(declare);
        }
        
        //buttons
        {
           submit = new JButton("Submit");
           submit.setFont(new Font("Raleway",Font.BOLD,12));
           submit.setBackground(Color.BLACK);
           submit.setForeground(Color.WHITE);
           submit.setBounds(100,680,200,30);
           submit.addActionListener(this);
           add(submit);
           
           cancel = new JButton("Cancel");
           cancel.setFont(new Font("Raleway",Font.BOLD,12));
           cancel.setBackground(Color.BLACK);
           cancel.setForeground(Color.WHITE);
           cancel.setBounds(500,680,200,30);
           cancel.addActionListener(this);
           add(cancel);
        }
                
        getContentPane().setBackground(Color.WHITE);
        setSize(850,900);
        setLocation(350,10);
        setVisible(true); 
    
    }
    @Override
    public void actionPerformed(ActionEvent ae){
         if(ae.getSource() == submit)
         {
            if(!declare.isSelected()){
                JOptionPane.showMessageDialog(null, "Please check the declaration first");
                return;
            }
              String atype = null;
             if(acc1.isSelected()) atype = "Saving Account";
             else if(acc2.isSelected()) atype = "Current Account";
             else if(acc3.isSelected()) atype = "Fixed Deposit Account";
             else if(acc4.isSelected()) atype = "Recurring Account";

           
         Random random = new Random();
         StringBuilder sb = new StringBuilder();

        for(int i = 0; i < 16; i++) {
            sb.append(random.nextInt(10));
        }
        String cardNo = sb.toString();
        String pinNo =""+(1000 + random.nextInt(9000)); 
        
        StringBuilder facility = new StringBuilder();

        if(s1.isSelected()) facility.append("ATM Card, ");
        if(s2.isSelected()) facility.append("Internet Banking, ");
        if(s3.isSelected()) facility.append("Mobile Banking, ");
        if(s4.isSelected()) facility.append("Email Alerts, ");
        if(s5.isSelected()) facility.append("Cheque Book, ");
        if(s6.isSelected()) facility.append("E-Statement, ");

        String finalFacility = facility.toString().trim();
        
        if(finalFacility.equals("")){
            JOptionPane.showMessageDialog(null,"Please select at least one facility");
            return;
         }
      


        if(finalFacility.endsWith(",")) {
            finalFacility = finalFacility.substring(0, finalFacility.length() - 1);
          }

       try{
             if(atype == null)
                {
                    JOptionPane.showMessageDialog(null, "Fill all the required fields");
                }else{
                    Conn c1 = new Conn();
                    String q1 = "insert into signup3 values('"+email+"','"+atype+"','"+cardNo+"','"+pinNo+"','"+finalFacility+"')";
                    c1.st.executeUpdate(q1);
                    JOptionPane.showMessageDialog(null, "Card Number: " + cardNo + "\n Pin:"+ pinNo);
                    
                    String q2 = "insert into login values('"+email+"','"+cardNo+"','"+pinNo+"')";
                    c1.st.executeUpdate(q2);
                    
                    
                    new Deposit(pinNo,email).setVisible(true);
                    setVisible(false);
                }
       } catch(Exception e){
                e.printStackTrace();
       }       
     }
        else if(ae.getSource() == cancel){

            try{
                Conn c1 = new Conn();

                c1.st.executeUpdate("delete from signup3 where email = '"+email+"'");
                c1.st.executeUpdate("delete from login where email = '"+email+"'");
                c1.st.executeUpdate("delete from signuptwo where email = '"+email+"'");
                c1.st.executeUpdate("delete from signup where email = '"+email+"'");

                JOptionPane.showMessageDialog(null,"Application Cancelled Successfully");
                setVisible(false);
                new Login().setVisible(true);

            }catch(Exception e){
                e.printStackTrace();
            }
          }
     }
      public static void main(String args[])
    {
        new SignUpThree("");
    }
}
