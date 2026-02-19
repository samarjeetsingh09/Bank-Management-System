
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;


public class SignupOne extends JFrame implements ActionListener{
     JLabel formNo,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15;
     JTextField t1,t2,t3,t4,t5,t6,t7;
     JButton next;
     ButtonGroup genderGrp,marryGrp;
     int number;
     JRadioButton male,female,married,unmarried,other;
     JDateChooser dateChooser;

    
    SignupOne()
    {
        setLayout(null);
        
        Random ran = new Random();
        number = 1000 + ran.nextInt(9000);
        
        
        formNo = new JLabel("Application Number. "+number);//jlabel basically ek component hota hai to display text and image
        formNo.setBounds(180, 20, 600, 40);
        formNo.setFont(new Font("Raleway",Font.BOLD,38));
        add(formNo);        

        l2 = new JLabel("Page 1: Personal Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(290,80,600,30);
        add(l2);
        
        l3 = new JLabel("Name:");
        l3.setFont(new Font("Raleway", Font.BOLD, 20));
        l3.setBounds(100,140,100,30);
        add(l3);
        t1 = new JTextField();
        t1.setFont(new Font("Raleway", Font.BOLD, 14));
        t1.setBounds(300,140,400,30);
        add(t1);


        
        l4 = new JLabel("Father's Name:");
        l4.setFont(new Font("Raleway", Font.BOLD, 20));
        l4.setBounds(100,190,200,30);
        add(l4);
        t2 = new JTextField();
        t2.setFont(new Font("Raleway", Font.BOLD, 14));
        t2.setBounds(300,190,400,30);
        add(t2);

                
        l5 = new JLabel("Date of Birth:");
        l5.setFont(new Font("Raleway", Font.BOLD, 20));
        l5.setBounds(100,240,200,30);
        add(l5);
        dateChooser = new JDateChooser();
        dateChooser.setBounds(300,240,400,30);
        add(dateChooser);
               

        
        l6 = new JLabel("Gender:");
        l6.setFont(new Font("Raleway", Font.BOLD, 20));
        l6.setBounds(100,290,200,30);
        add(l6);
        male = new JRadioButton("Male");
        male.setBounds(300,290,60,30);
        male.setBackground(Color.white);
        add(male);
        female = new JRadioButton("Female");
        female.setBounds(400,290,100,30);
        female.setBackground(Color.white);
        add(female);
        
        genderGrp = new ButtonGroup();//to make select only one radio button at a time
        genderGrp.add(male);
        genderGrp.add(female);
        

        l7 = new JLabel("Email Address:");
        l7.setFont(new Font("Raleway", Font.BOLD, 20));
        l7.setBounds(100,340,200,30);
        add(l7);
        t3 = new JTextField();
        t3.setFont(new Font("Raleway", Font.BOLD, 14));
        t3.setBounds(300,340,400,30);
        add(t3);
                
        l8 = new JLabel("Marital Status:");
        l8.setFont(new Font("Raleway", Font.BOLD, 20));
        l8.setBounds(100,390,200,30);
        add(l8);
         married = new JRadioButton("Married");
        married.setBounds(300,390,100,30);
        married.setBackground(Color.white);
        add(married);
         unmarried = new JRadioButton("UnMarried");
        unmarried.setBounds(400,390,100,30);
        unmarried.setBackground(Color.white);
        add(unmarried);
         other = new JRadioButton("Other");
        other.setBounds(500,390,100,30);
        other.setBackground(Color.white);
        add(other);
        
        marryGrp = new ButtonGroup();
        marryGrp.add(married);
        marryGrp.add(unmarried);
        marryGrp.add(other);

        
        l9 = new JLabel("Address:");
        l9.setFont(new Font("Raleway", Font.BOLD, 20));
        l9.setBounds(100,440,200,30);
        add(l9);
        t4 = new JTextField();
        t4.setFont(new Font("Raleway", Font.BOLD, 14));
        t4.setBounds(300,440,400,30);
        add(t4);
        

        
        l10 = new JLabel("City:");
        l10.setFont(new Font("Raleway", Font.BOLD, 20));
        l10.setBounds(100,490,200,30);
        add(l10);
        t5 = new JTextField();
        t5.setFont(new Font("Raleway", Font.BOLD, 14));
        t5.setBounds(300,490,400,30);
        add(t5);
        
        l11 = new JLabel("Pin Code:");
        l11.setFont(new Font("Raleway", Font.BOLD, 20));
        l11.setBounds(100,540,200,30);
        add(l11);      
        t6 = new JTextField();
        t6.setFont(new Font("Raleway", Font.BOLD, 14));
        t6.setBounds(300,540,400,30);
        add(t6);
        
        
        l12 = new JLabel("State:");
        l12.setFont(new Font("Raleway", Font.BOLD, 20));
        l12.setBounds(100,590,200,30);
        add(l12);
        t7 = new JTextField();
        t7.setFont(new Font("Raleway", Font.BOLD, 14));
        t7.setBounds(300,590,400,30);
        add(t7);
        
        
        next = new JButton("next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(610,660,90,30);
        next.addActionListener(this);
        add(next);
        
//        l13 = new JLabel("Date");
//        l13.setFont(new Font("Raleway", Font.BOLD, 14));
//        
//        l14 = new JLabel("Month");
//        l14.setFont(new Font("Raleway", Font.BOLD, 14));
//        
//        l15 = new JLabel("Year");
//        l15.setFont(new Font("Raleway", Font.BOLD, 14));

        getContentPane().setBackground(Color.WHITE);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true); 
         
    }
    public void actionPerformed(ActionEvent ae){
      String formNo = ""+number;
      String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
      String gender = null;
        if(male.isSelected()) gender = "Male";
        else if(female.isSelected()) gender = "Female";

      String Marry = null;
      if(married.isSelected())
      {
          Marry = "Married";
      }
      else if(unmarried.isSelected())
      {
          Marry = "Unmarried";
      }
      else
      {
          Marry = "Other";
      }
      
        String name = t1.getText();
        String fname = t2.getText();
        String email = t3.getText();
        String address = t4.getText();
        String city = t5.getText();
        String pincode = t6.getText();
        String state = t7.getText();

      
      try{
        if(t1.getText().equals("") || t2.getText().equals("") || t3.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Fill all the required fields");
        }
        else
        {
        Conn c1 = new Conn();
        String q1 = "insert into signup values('"+formNo+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+Marry+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
        c1.st.executeUpdate(q1);
        
        setVisible(false);
        new SignUpTwo(email).setVisible(true);
        }
      }catch(Exception e){
        e.printStackTrace();
        }
    }
    public static void main(String args[])
    {
        new SignupOne();
    }
}
