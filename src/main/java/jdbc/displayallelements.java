package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class displayallelements {

	public static void main(String[] args) throws SQLException {

		try (
			Connection connection = DriverManager.getConnection(
					helperclass.getUrl() + "postgresqljdbc",
					helperclass.getUser(),
					helperclass.getPassword());
		) {

			Statement statement = connection.createStatement();

			ResultSet result = statement.executeQuery("select * from product");

			while (result.next()) {

				System.out.println("ID: " + result.getInt(1));
				System.out.println("Name: " + result.getString(2));
				System.out.println("----------------------------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}