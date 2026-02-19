
package bank.management.system;

import java.sql.*;

public class Conn {
    Connection con;
    Statement st;
    public Conn()
    {
        try{
            //step 1 -- register the jdbs driver
//            Class.forName(com.mysql.cj.jdbc.Driver);
            
            
            //step 2 --- create connection
            con = DriverManager.getConnection("jdbc:mysql:///bank_management_system","root","MySQL@#$09");
            
            //step 3 --- create statement
            st = con.createStatement();
                    
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
