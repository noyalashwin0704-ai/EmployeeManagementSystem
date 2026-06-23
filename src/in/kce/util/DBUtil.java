package in.kce.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getConnection() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            String url = "jdbc:oracle:thin:@172.16.100.14:1521:orcll";
            String user = "i717824338";
            String pass = "i717824338";

            Connection connection = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected Successfully");

            return connection;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}