package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class dynamicquery {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try(
            Connection connection = DriverManager.getConnection(
                    helperclass.getUrl()+"postgresjdbc",
                    helperclass.getUser(),
                    helperclass.getPassword());
        )
        {
            PreparedStatement stmt = connection.prepareStatement(
                    "insert into employee(name,dept,gender) values(?,?,?)");

            String choice = "y";

            while(choice.equalsIgnoreCase("y"))
            {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter Gender: ");
                String gender = sc.nextLine();

                stmt.setString(1, name);
                stmt.setString(2, dept);
                stmt.setString(3, gender);

                stmt.executeUpdate();

                System.out.println("Record inserted successfully");

                System.out.print("Do you want to insert another employee? (y/n): ");
                choice = sc.nextLine();
            }

            System.out.println("Program ended.");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        sc.close();
    }
}