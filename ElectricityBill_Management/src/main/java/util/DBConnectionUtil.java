package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionUtil {

    private static final String url =
            "jdbc:mysql://localhost:3306/electricitybilling";

    private static final String user = "root";
    private static final String pass = "Gopi@123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}