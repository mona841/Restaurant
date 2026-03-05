package desktopapps.demo.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

/**
 * The {@code ProductsStore} class manages the list of products in memory and synchronizes them
 * with the MySQL database. Supports loading, adding, updating, and deleting
 * products from the ObservableList and database.
 */

public class ProductsStore {
    /**
     * observable list of products. Changes made to the list
     * will automatically be reflected in JavaFX UI components.
     */
    private final ObservableList<Product> products = FXCollections.observableArrayList();

    /**
     * Construct a new {@code ProductsStore} and initialize product list
     * by loading data from database.
     */
    public ProductsStore() {
        try {
            // JDBC Setup
            Class.forName("com.mysql.cj.jdbc.Driver"); //Loads MySQL JDBC driver class to establish a connection with the MySQL database
            String dbURL = "jdbc:mysql://localhost:3306/Restaurant_management"; //Specifies the URL of the MySQL database
            String dbUsername = "root"; //username for connecting to database
            String dbPassword = "123456"; //password for database
            Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword); //connection to the database using the provided URL, username, and password

            // Query
            Statement stmt = conn.createStatement(); //Creates a Statement object to execute SQL queries
            String query = "SELECT * FROM products"; //Defines a query to select all rows from the products table
            ResultSet rs = stmt.executeQuery(query); //Executes the query and stores the result in a ResultSet object(contains the data returned by the database)

            // Populate products list
            while (rs.next()) { //Loops through each row in ResultSet
                String name = rs.getString("name"); //gets name field from current row
                int price = rs.getInt("price"); //gets price field from current row
                int quantity = rs.getInt("quantity"); //gets quantity field from current row
                products.add(new Product(name, price, quantity)); //creates new product list from retrieved values and add it to the product list
            }

            // Close everything
            rs.close();
            stmt.close();
            conn.close();
            //Catches any exceptions (SQL errors) and prints error message to the console
        } catch (Exception ex) {
            System.out.println("Database error: " + ex.getMessage());
        }
    }

    /**
     * @return list of products
     */
    public ObservableList<Product> getProductsList() {
        return products;
    }

    /**
     * Add a product to observable list and database.
     * @param product the product to add
     */
    public void addProduct(Product product) {
        //make sure the product is not empty, then add the product
        if (product != null) {
            products.add(product);
            try {
                //same as before
                Class.forName("com.mysql.cj.jdbc.Driver");
                String dbURL = "jdbc:mysql://localhost:3306/Restaurant_management";
                String dbUsername = "root";
                String dbPassword = "123456";
                Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);

                Statement stmt = conn.createStatement();
                //Defines SQL query to insert a new product to the products table with it's name, price, and quantity
                String query = "INSERT INTO products (name, price, quantity) VALUES (\"" +
                        product.getName() + "\", " +
                        product.getPrice() + ", " +
                        product.getQuantity() + ")";
                stmt.executeUpdate(query); //excecute it, adds the new product to the database

                //close everything
                stmt.close();
                conn.close();
                //Catches any exceptions (SQL errors) and prints error message to the console
            } catch (Exception ex) {
                System.out.println("Insert error: " + ex.getMessage());
            }
        }
    }

    /**
     * Delete product from observable list and database.
     * @param product product to delete
     */
    public void deleteProduct(Product product) {
        //make sure the product is not empty before, then remove the product
        if (product != null) {
            products.remove(product);
            try {
                //same as before
                Class.forName("com.mysql.cj.jdbc.Driver");
                String dbURL = "jdbc:mysql://localhost:3306/Restaurant_management";
                String dbUsername = "root";
                String dbPassword = "123456";
                Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
                //Defines SQL query to delete a product from the products table
                Statement stmt = conn.createStatement();
                String query = "DELETE FROM products WHERE name=\"" + product.getName() + "\"";
                stmt.executeUpdate(query);

                //close everything
                stmt.close();
                conn.close();
                //Catches any exceptions (SQL errors) and prints error message to the console
            } catch (Exception ex) {
                System.out.println("Delete error: " + ex.getMessage());
            }
        }
    }

    /**
     * Update product in observable list and database.
     * @param product existing product to update
     * @param name product's new name
     * @param price product's new price
     * @param quantity product's new quantity
     */
    public void updateProduct(Product product, String name, int price, int quantity) {
        //first make sure product is not empty, then save the original nam of the product before updating it (to locate the correct product in the database before updating it)
        if (product != null) {
            String oldName = product.getName();

            product.setName(name); //updates product name
            product.setPrice(price); //update product price
            product.setQuantity(quantity); //update product quantity

            try {
                //same as before
                Class.forName("com.mysql.cj.jdbc.Driver");
                String dbURL = "jdbc:mysql://localhost:3306/Restaurant_management";
                String dbUsername = "root";
                String dbPassword = "123456";
                Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);

                //Defines SQL query to update a product from the products table with it's name price and quantity
                Statement stmt = conn.createStatement();
                String query = "UPDATE products SET name=\"" + name +
                        "\", price=" + price +
                        ", quantity=" + quantity +
                        " WHERE name=\"" + oldName + "\"";
                stmt.executeUpdate(query);

                //close everything
                stmt.close();
                conn.close();
                //Catches any exceptions (SQL errors) and prints error message to the console
            } catch (Exception ex) {
                System.out.println("Update error: " + ex.getMessage());
            }
        }
    }
}