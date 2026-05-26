package com.day5proj2.util;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBUtil {

    public static Connection getConnection() {
        Connection con = null;
        try {

            Class.forName("org.postgresql.Driver");

            con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/issuetracker",
                    "postgres",
                    "root@123"
            );

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}