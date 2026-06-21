package jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class using_sp_dynamically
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
	        			"call sp_insert_employee(?,?,?)");
	        			
	        	System.out.println("enter the employee name: ");	
	        	stmt.setString(1, sc.nextLine());
	        	System.out.println("enter the employee department");
	        	stmt.setString(2, sc.nextLine());
	        	System.out.println("enter the employee gender: ");
	        	stmt.setString(3, sc.nextLine());
	        	stmt.execute();
	        	System.out.println("employee inserted successfully");
	        }
	        catch(SQLException e) {
	        	 e.printStackTrace();
	        }
	        	
	        			
	        }
	 }



