package jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class using_functions_dynamically
{
	public static void main(String[] args) 
	 {

	        try(
	            Connection c = DriverManager.getConnection(
	                    helperclass.getUrl()+"postgresjdbc",
	                    helperclass.getUser(),
	                    helperclass.getPassword());
	        		Scanner sc = new Scanner(System.in))
	        {
	        	CallableStatement stmt=c.prepareCall(
	        			"select fn_count_by_gender(?)");
	        	stmt.setString(1,"m");
	        	ResultSet count=stmt.executeQuery();
	        	if(count.next()) {
	        		System.out.println("count:"+ count.getInt(1));
	        	}
	        }
	        
	        	catch(SQLException e) {
		        	 e.printStackTrace();
		        }
		        	

}
 }

