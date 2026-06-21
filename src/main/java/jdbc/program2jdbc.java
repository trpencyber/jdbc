package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class program2jdbc {

	public static void main(String[] args) {

		try (
			Connection connection = DriverManager.getConnection(
					"jdbc:postgresql://localhost:5432/postgresqljdbc",
					"postgres",
					"root");
		) {

			Statement statement = connection.createStatement();

			statement.execute(
					"insert into product values (1,'laptop'),(2,'desktop'),(3,'supercomputer')"
			);

			System.out.println("Product inserted successfully");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
