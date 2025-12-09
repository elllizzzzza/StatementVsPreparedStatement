package practice;

import java.sql.Connection;

public class DriverManager {

    private static final String URL = "jdbc:postgresql://localhost:5444/capstone";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";

    public static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
