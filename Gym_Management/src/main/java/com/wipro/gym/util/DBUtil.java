package com.wipro.gym.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getDBConnection() {
        Connection con = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "sanjana",
                    "123456789");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
