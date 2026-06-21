package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcdelete {


	public static void main(String[] args) throws SQLException 
	{
		try(// establish the connection
				Connection connection=DriverManager.getConnection(helperclass.getUrl()+"postgresjdbc",
						helperclass.getUser(),helperclass.getPassword());
				)
		{
			//creating the statement
			Statement statement=connection.createStatement();	
			//execute the sql query
			statement.execute("deleted product"+ "where id=1");
			System.out.println("product deleted successfully");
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
