package practice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        System.out.println("Statement test: ");
        statementTest("'John' OR '1' = '1'");

        System.out.println("PrepStatement test: ");
        preparedStatementTest("'John' OR '1' = '1'");

    }

    public static void statementTest(String name) {
        try {
            Connection con = DriverManager.getConnection();
            Statement statement = con.createStatement();

            String query = "SELECT * FROM users WHERE name = " + name;

            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                System.out.println(resultSet.getString("name") + " " + resultSet.getString("surname"));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void preparedStatementTest(String name) {
        try {
            Connection con = DriverManager.getConnection();
            String query = "SELECT * FROM users WHERE name = ?";
            PreparedStatement statement = con.prepareStatement(query);

            statement.setString(1, name);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                System.out.println(resultSet.getString("name") + " " + resultSet.getString("surname"));
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}