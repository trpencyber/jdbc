package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbc3 {

		public static void main(String[] args) throws SQLException 
		{
			try(// establish the connection
					Connection connection=DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgresqljdbc","postgres","root");
					)
			{
				//creating the statement
				Statement statement=connection.createStatement();	
				//execute the sql query
				
				int rows =statement.executeUpdate("update  products"+ "set name='rex'"+ "where id=1");
				System.out.println("product is updated"+"\n. of rows affected"+rows);
			}
			//closing the connection
			//not required if we are using
			//try resource block
			//connection.close();
		 catch(SQLException e) {
			e.printStackTrace();

		}
		}

	}
		// TODO Auto-generated method stub
