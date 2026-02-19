
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


public class SignUpTwo extends JFrame implements ActionListener{
     JLabel l2,l3,l4,l5,l6,l8,l9,l10,l11,l12;
     JTextField t1,t2,t3,t4,t5;
     JButton next;
     ButtonGroup seniorGrp,accountGrp;
     JRadioButton have,notHave,senior,notSenior;
     JComboBox category,education,occupation,religion;
     String email;

    
    SignUpTwo(String email)
    {
        this.email = email;
        setLayout(null);
        setTitle("New Account Data Page Two:");     
        
//        formNo = new JLabel("Application Number. "+number);//jlabel basically ek component hota hai to display text and image
//        formNo.setBounds(180, 20, 600, 40);
//        formNo.setFont(new Font("Raleway",Font.BOLD,38));
//        add(formNo);        

        l2 = new JLabel("Page 2: Additional Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(290,80,600,30);
        add(l2);
        
        l3 = new JLabel("Religion:");
        l3.setFont(new Font("Raleway", Font.BOLD, 20));
        l3.setBounds(100,140,100,30);
        add(l3);
        //now we need to add a drop box
        String religionValue[] = {"Hindu","Muslim","Sikh","Christian","Other"};
        religion = new JComboBox(religionValue);
        religion.setBackground(Color.WHITE);
        religion.setBounds(300,140,400,30);
        add(religion);


        
        l4 = new JLabel("Category:");
        l4.setFont(new Font("Raleway", Font.BOLD, 20));
        l4.setBounds(100,190,200,30);
        add(l4); 
        //now we need to add a drop box
        String categoryValue[] = {"General","OBC","SC","ST","Other"};
        category = new JComboBox(categoryValue);
        category.setBackground(Color.WHITE);
        category.setBounds(300,190,400,30);
        add(category);
        

                
        l5 = new JLabel("Income:");
        l5.setFont(new Font("Raleway", Font.BOLD, 20));
        l5.setBounds(100,240,200,30);
        add(l5);
        t1 = new JTextField();
        t1.setFont(new Font("Raleway", Font.BOLD, 14));
        t1.setBounds(300,240,400,30);
        add(t1);
               
       
        l6 = new JLabel("Qualification:");
        l6.setFont(new Font("Raleway", Font.BOLD, 20));
        l6.setBounds(100,290,200,30);
        add(l6);
        String educationValue[] = {"Non graduate","Graduate","Post Graduate","PHD","Other"};
        education = new JComboBox(educationValue);
        education.setBackground(Color.WHITE);
        education.setBounds(300,290,400,30);
        add(education);
                
        l8 = new JLabel("Occupation:");
        l8.setFont(new Font("Raleway", Font.BOLD, 20));
        l8.setBounds(100,340,200,30);
        add(l8);
        String occupationValues[] = {"Employee","Self Employeed","Buisness Man","Student","Other"};
        occupation = new JComboBox(occupationValues);
        occupation.setBackground(Color.WHITE);
        occupation.setBounds(300,340,400,30);
        add(occupation);

        
        l9 = new JLabel("Pan_Number:");
        l9.setFont(new Font("Raleway", Font.BOLD, 20));
        l9.setBounds(100,390,200,30);
        add(l9);
        t4 = new JTextField();
        t4.setFont(new Font("Raleway", Font.BOLD, 14));
        t4.setBounds(300,390,400,30);
        add(t4);
        

        
        l10 = new JLabel("Adhar Number:");
        l10.setFont(new Font("Raleway", Font.BOLD, 20));
        l10.setBounds(100,440,200,30);
        add(l10);
        t5 = new JTextField();
        t5.setFont(new Font("Raleway", Font.BOLD, 14));
        t5.setBounds(300,440,400,30);
        add(t5);
        
        l11 = new JLabel("Senior Citizen:");
        l11.setFont(new Font("Raleway", Font.BOLD, 20));
        l11.setBounds(100,490,200,30);
        add(l11);      
        senior = new JRadioButton("Yes");
        senior.setBounds(300,490,100,30);
        senior.setBackground(Color.white);
        add(senior);
        notSenior = new JRadioButton("No");
        notSenior.setBounds(400,490,100,30);
        notSenior.setBackground(Color.white);
        add(notSenior);
         
        seniorGrp = new ButtonGroup();
        seniorGrp.add(senior);
        seniorGrp.add(notSenior);
       
        
        
        l12 = new JLabel("Existing Account:");
        l12.setFont(new Font("Raleway", Font.BOLD, 20));
        l12.setBounds(100,540,200,30);
        add(l12);
        have = new JRadioButton("Yes");
        have.setBounds(300,540,100,30);
        have.setBackground(Color.white);
        add(have);
        notHave = new JRadioButton("No");
        notHave.setBounds(400,540,100,30);
        notHave.setBackground(Color.white);
        add(notHave);
         
        accountGrp = new ButtonGroup();
        accountGrp.add(have);
        accountGrp.add(notHave);
        
        
        next = new JButton("next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(610,600,90,30);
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
     
      String seniorCitizen = null;
        if(senior.isSelected()) seniorCitizen = "Yes";
        else if(notSenior.isSelected()) seniorCitizen = "No";

      String account = null;
      if(have.isSelected())
      {
          account = "Yes";
      }
      else if(notHave.isSelected())
      {
          account = "No";
      }
     
        String vreligion = (String)religion.getSelectedItem();
        String vcategory = (String)category.getSelectedItem();
        String income = t1.getText();
        String veducation = (String)education.getSelectedItem();
        String voccupation = (String)occupation.getSelectedItem();
        String pan_number = t4.getText();
        String adhar_num = t5.getText();

      
      try{
        if(vreligion.equals("") || vcategory.equals("") || veducation.equals("")){
            JOptionPane.showMessageDialog(null,"Fill all the required fields");
        }
        else
        {
        Conn c1 = new Conn();
        String q1 = "insert into signupTwo values('"+email+"','"+vreligion+"','"+vcategory+"','"+income+"','"+veducation+"','"+voccupation+"','"+pan_number+"','"+adhar_num+"','"+seniorCitizen+"','"+account+"')";
        c1.st.executeUpdate(q1);
        setVisible(false);
        new SignUpThree(email).setVisible(true);
        }
      }catch(Exception e){
        e.printStackTrace();
        }
    }
    public static void main(String args[])
    {
        new SignUpTwo("");
    }
}
