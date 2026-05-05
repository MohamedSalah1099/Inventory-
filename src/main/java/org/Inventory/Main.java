package org.Inventory;

import org.Inventory.model.*;
import org.Inventory.service.InventoryService;
import org.Inventory.util.JsonUtil;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        InventoryService inventory = new InventoryService();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            printMenu();

            int choice = readInt(scanner, "Choose option: ");

            switch (choice) {

                case 1 -> addProduct(scanner, inventory);

                case 2 -> removeProduct(scanner, inventory);

                case 3 -> viewStock(inventory);

                case 4 -> viewHistory(inventory);

                case 5 -> showLowStock(inventory);

                case 6 -> showExpensiveProducts(inventory);

                case 7 -> showTotalStock(inventory);

                case 8 -> saveToJson(inventory);

                case 0 -> {
                    running = false;
                    System.out.println("Exiting...");
                }

                default -> System.out.println("Invalid choice");
            }
        }

        scanner.close();
    }

    // ================= MENU =================

    private static void printMenu() {
        System.out.println("\n=== INVENTORY MENU ===");
        System.out.println("1. Add Product");
        System.out.println("2. Remove Product");
        System.out.println("3. View Stock");
        System.out.println("4. View History");
        System.out.println("5. View Low Stock (<10)");
        System.out.println("6. View Expensive Products (>100)");
        System.out.println("7. View Total Stock");
        System.out.println("8. Save Stock to JSON");
        System.out.println("0. Exit");
    }

    // ================= ACTIONS =================

    private static void addProduct(Scanner scanner, InventoryService inventory) {

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        double price = readDouble(scanner, "Enter price: ");
        int quantity = readInt(scanner, "Enter quantity: ");

        Category category = readCategory(scanner);

        Product product = new Product(name, price, category);

        inventory.addStock(product, quantity);

        System.out.println("Product added successfully.");
    }

    private static void removeProduct(Scanner scanner, InventoryService inventory) {

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        int quantity = readInt(scanner, "Enter quantity: ");

        Category category = readCategory(scanner);
        Product product = new Product(name, 0, category);

        try {
            inventory.removeStock(product, quantity);
            System.out.println("Stock removed.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewStock(InventoryService inventory) {
        System.out.println("\n=== STOCK ===");

        if (inventory.getALLStock().isEmpty()) {
            System.out.println("No products.");
            return;
        }

        inventory.getALLStock().forEach((p, q) ->
                System.out.println(p + " -> " + q)
        );
    }

    private static void viewHistory(InventoryService inventory) {
        System.out.println("\n=== HISTORY ===");

        if (inventory.getHistory().isEmpty()) {
            System.out.println("No history.");
            return;
        }

        inventory.getHistory().forEach(System.out::println);
    }

    // ================= STREAMS =================

    private static void showLowStock(InventoryService inventory) {
        System.out.println("\n=== LOW STOCK (<10) ===");

        inventory.getALLStock().entrySet().stream()
                .filter(e -> e.getValue() < 10)
                .forEach(e ->
                        System.out.println(e.getKey() + " -> " + e.getValue())
                );
    }

    private static void showExpensiveProducts(InventoryService inventory) {
        System.out.println("\n=== EXPENSIVE PRODUCTS (>100) ===");

        inventory.getALLStock().keySet().stream()
                .filter(p -> p.price() > 100)
                .forEach(System.out::println);
    }

    private static void showTotalStock(InventoryService inventory) {
        int total = inventory.getALLStock().values().stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("\nTotal stock quantity: " + total);
    }

    // ================= JSON =================

    private static void saveToJson(InventoryService inventory) {
        JsonUtil.save(inventory.getALLStock(), "stock.json");
        System.out.println("Stock saved to stock.json");
    }

    // ================= INPUT HELPERS =================

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (Exception e) {
                System.out.println("Invalid number, try again.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (Exception e) {
                System.out.println("Invalid number, try again.");
            }
        }
    }

    private static Category readCategory(Scanner scanner) {
        System.out.println("Choose category:");
        for (Category c : Category.values()) {
            System.out.println("- " + c);
        }

        while (true) {
            try {
                String input = scanner.nextLine().toUpperCase();
                return Category.valueOf(input);
            } catch (Exception e) {
                System.out.println("Invalid category, try again.");
            }
        }
    }
}