package com.votingsystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestDBConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/votingsys?useSSL=false&serverTimezone=UTC";
        String username = "root";
        String password = "root1234";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to database!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
