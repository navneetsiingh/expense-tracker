package org.example;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = DbConnection.getConnection()) {
            System.out.println("Connected: " + !conn.isClosed());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
