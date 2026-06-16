/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Fall_2025_2026_4;

import java.sql.*;
import java.util.Random;

/**
 *
 * @author Dell
 */


public class Fall_2025_2026_4 {

    Connection con=null;
    Statement  state=null,state2;
    ResultSet   rs=null;
    
    Random    R=null;
    /**
     * @param args the command line arguments
     */
    
    private Connection  makeConnection() throws ClassNotFoundException, SQLException
    {
        String Driver="sun.jdbc.odbc.JdbcOdbcDriver";
        String URL="jdbc:odbc:bye";
        
        Class.forName(Driver);
        
        return DriverManager.getConnection(URL);
 
    }
    
    public    Fall_2025_2026_4() throws ClassNotFoundException, SQLException
    {
        
        super();
        
        R= new Random();
        
        con=makeConnection();
        state= con.createStatement();
      
        
        //state.execute("delete from emp;");
        
        String  S="insert into emp values(";
        S+=R.nextInt(10000)+",'"+"Ale"+R.nextInt(100)+"',"+R.nextInt(40)+","+R.nextInt(100)+","+R.nextInt(10000)+");";
        
         System.out.println(S); 
        System.out.println(state.executeUpdate(S));
       
        rs=state.executeQuery("select * from emp");
        
        while ( rs.next())
        {
            System.out.println(rs.getObject(1));
        }
    }
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // TODO code application logic here
        
        new Fall_2025_2026_4();
    }
    
}
