package com.inventory;

import java.sql.*;

public class ProductDAO {
    private Connection con;

    public ProductDAO() throws SQLException {
        try {
            Class.forName("com.mysql.jdbc.Driver");  // Load driver for MySQL 5.5
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root";
        String password = "root"; // replace with your MySQL password
        con = DriverManager.getConnection(url, user, password);
    }

    public void addProduct(Product p) throws SQLException, DuplicateProductException {
        String checkSql = "SELECT * FROM products WHERE id=?";
        PreparedStatement ps = con.prepareStatement(checkSql);
        ps.setInt(1, p.getId());
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            throw new DuplicateProductException("Product with ID " + p.getId() + " already exists.");
        }

        String sql = "INSERT INTO products (id, name, category, price) VALUES (?, ?, ?, ?)";
        ps = con.prepareStatement(sql);
        ps.setInt(1, p.getId());
        ps.setString(2, p.getName());
        ps.setString(3, p.getCategory());
        ps.setDouble(4, p.getPrice());
        ps.executeUpdate();
        System.out.println("Product added successfully!");
    }

    public void listAllProducts() throws SQLException {
        String sql = "SELECT * FROM products";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Product p = new Product(rs.getInt("id"), rs.getString("name"),
                    rs.getString("category"), rs.getDouble("price"));
            System.out.println(p);
        }
    }

    public void displayUniqueCategories() throws SQLException {
        String sql = "SELECT DISTINCT category FROM products";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        System.out.println("Unique Categories:");
        while (rs.next()) {
            System.out.println("- " + rs.getString("category"));
        }
    }

    public void displayProductsByCategory(String category) throws SQLException {
        String sql = "SELECT * FROM products WHERE category=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, category);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.printf("ID: %03d | Name: %s | Price: %.2f\n",
                    rs.getInt("id"), rs.getString("name"), rs.getDouble("price"));
        }
    }

    public void findProductById(int id) throws SQLException, ProductNotFoundException {
        String sql = "SELECT * FROM products WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Product p = new Product(rs.getInt("id"), rs.getString("name"),
                    rs.getString("category"), rs.getDouble("price"));
            System.out.println("Product Found:");
            System.out.println(p);
        } else {
            throw new ProductNotFoundException("Product with ID " + id + " not found.");
        }
    }
}
