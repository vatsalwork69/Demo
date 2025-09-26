package kkjdbc;
import java.sql.*;
public class FetchRecord 
{
	public static void main(String[] args) 
	{
        Connection con; // connection object
        try
        {
        	//Loading driver 
           	Class.forName("oracle.jdbc.OracleDriver");
         		
                //Building bridge between java & database
                con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", 
		"KK", "KK");
        		 
                //Building query
         	String query="Select * from Student order by Sno";
        		
                //Firing query to database
		Statement stmt=con.createStatement();
       		
		ResultSet rs=stmt.executeQuery(query);
        	//Iterating records
        	while(rs.next())
         	{
           		System.out.println(rs.getString("Sno") + " " + rs.getString("Sname")
			 + " " + rs.getString("Sage"));
         	}
         	rs.close();
         	stmt.close();
         	con.close();
       	}       
        catch(Exception e){
            System.out.println(e);
        }
    }
 }
    

