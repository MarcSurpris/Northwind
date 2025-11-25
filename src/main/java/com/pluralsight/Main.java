package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        try {
            if (args.length != 2) {
                System.out.println("");
                System.exit(1);
            }

            Scanner scanner = new Scanner(System.in);

            String username = args[0];
            String password = args[1];

            System.out.print("Please enter either Id, ProductName, price, or stock");

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind",
                    username,
                    password

            );

            String query = "SELECT ProductId, ProudctName, UnitPrice, UnitsInStock FROM product";

            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                int ProductId = results.getInt("ProductId");
                String ProductName = results.getString("ProductName");
                double price = results.getDouble("Price");
                int stock = results.getInt("stock");
                System.out.println("ProductId" + ProductId);
                System.out.println("ProductName" + ProductName);
                System.out.println("price" + price);
                System.out.println("stock" + stock);
            }

            results.close();
            statement.close();
            connection.close();


        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}