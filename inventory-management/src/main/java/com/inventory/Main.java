package com.inventory;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            ProductDAO dao = new ProductDAO();
            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n--- Inventory Management ---");
                System.out.println("1. Add Product");
                System.out.println("2. List All Products");
                System.out.println("3. Display Unique Categories");
                System.out.println("4. Display Products by Category");
                System.out.println("5. Find Product by ID");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble(); sc.nextLine();
                        try {
                            dao.addProduct(new Product(id, name, category, price));
                        } catch (DuplicateProductException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    case 2:
                        dao.listAllProducts();
                        break;
                    case 3:
                        dao.displayUniqueCategories();
                        break;
                    case 4:
                        System.out.print("Enter category: ");
                        String cat = sc.nextLine();
                        dao.displayProductsByCategory(cat);
                        break;
                    case 5:
                        System.out.print("Enter Product ID: ");
                        int pid = sc.nextInt(); sc.nextLine();
                        try {
                            dao.findProductById(pid);
                        } catch (ProductNotFoundException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    case 6:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 6);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
