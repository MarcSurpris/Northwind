package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)  {
            if (args.length != 2) {
                System.out.println("Please enter either Id, ProductName, price, or stock : ");
                System.exit(1);
            }

            String username = args[0];
            String password = args[1];

            Connection connection = null;
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");

                connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind",
                    username,
                    password

            );

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("What do you want to do?");
                System.out.println("1) Display all products");
                System.out.println("2) Display all customers");
                System.out.println("0) Exit");
                System.out.print("Select an option: ");

                int option = scanner.nextInt();

                if (option == 0) {
                    break;
                } else if (option == 1) {
                    String query = "SELECT ProductId, ProductName, UnitPrice, UnitsInStock FROM products";
                    PreparedStatement statement = connection.prepareStatement(query);
                    ResultSet results = statement.executeQuery(query);


                    while (results.next()) {
                        int ProductId = results.getInt("ProductId");
                        String ProductName = results.getString("ProductName");
                        double UnitPrice = results.getDouble("UnitPrice");
                        int UnitsInStock = results.getInt("UnitsInStock");

                        System.out.println("ProductId : " + ProductId);
                        System.out.println("ProductName: " + ProductName);
                        System.out.println("UnitPrice: " + UnitPrice);
                        System.out.println("UnitsInStock: " + UnitsInStock);
                        System.out.println("-----------------------------------");
                    }
                    results.close();
                    statement.close();
                } else if (option == 2) {
                    String query = "SELECT ContactName, CompanyName, City, Country, Phone FROM Customers ORDER BY Country";
                    PreparedStatement statement = connection.prepareStatement(query);
                    ResultSet results = statement.executeQuery();

                    while (results.next()) {
                        String contactName = results.getString("ContactName");
                        String companyName = results.getString("CompanyName");
                        String city = results.getString("City");
                        String country = results.getString("Country");
                        String phone = results.getString("Phone");

                        System.out.println("ContactName: " + contactName);
                        System.out.println("CompanyName: " + companyName);
                        System.out.println("City: " + city);
                        System.out.println("Country: " + country);
                        System.out.println("Phone: " + phone);
                    }

                    results.close();
                    statement.close();
                } else {
                    System.out.println("Invalid option. Please try again");
                }
            }
        } catch (ClassNotFoundException | SQLException e ){
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try{
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}