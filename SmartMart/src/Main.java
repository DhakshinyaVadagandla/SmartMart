import dao.CustomerDAO;
import dao.OrderDAO;
import dao.ProductDAO;
import model.Customer;
import model.Product;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final CustomerDAO customerDAO = new CustomerDAO();
    private static final ProductDAO productDAO = new ProductDAO();
    private static final OrderDAO orderDAO = new OrderDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=========================================");
            System.out.println("  SMARTMART SALES & INVENTORY SYSTEM     ");
            System.out.println("=========================================");
            System.out.println("1. Customer Management");
            System.out.println("2. Product Management");
            System.out.println("3. Order Management");
            System.out.println("4. Reports");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> customerMenu();
                case 2 -> productMenu();
                case 3 -> orderMenu();
                case 4 -> reportsMenu();
                case 5 -> {
                    System.out.println("Exiting SmartMart System. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // ------------------- 1. CUSTOMER MANAGEMENT -------------------
    private static void customerMenu() {
        System.out.println("\n--- Customer Management ---");
        System.out.println("1. Add Customer");
        System.out.println("2. Update Customer");
        System.out.println("3. Delete Customer");
        System.out.println("4. Search Customer by ID");
        System.out.println("5. View All Customers");
        System.out.print("Choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> {
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Phone: ");
                String phone = scanner.nextLine();
                System.out.print("Enter Email: ");
                String email = scanner.nextLine();
                System.out.print("Enter City: ");
                String city = scanner.nextLine();

                if (customerDAO.addCustomer(new Customer(name, phone, email, city))) {
                    System.out.println("Customer added successfully!");
                } else {
                    System.out.println("Failed to add customer.");
                }
            }
            case 2 -> {
                System.out.print("Enter Customer ID to update: ");
                int id = getIntInput();
                System.out.print("Enter New Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter New Phone: ");
                String phone = scanner.nextLine();
                System.out.print("Enter New Email: ");
                String email = scanner.nextLine();
                System.out.print("Enter New City: ");
                String city = scanner.nextLine();

                if (customerDAO.updateCustomer(new Customer(id, name, phone, email, city))) {
                    System.out.println("Customer updated successfully!");
                } else {
                    System.out.println("Update failed!");
                }
            }
            case 3 -> {
                System.out.print("Enter Customer ID to delete: ");
                int id = getIntInput();
                if (customerDAO.deleteCustomer(id)) {
                    System.out.println("Customer deleted!");
                } else {
                    System.out.println("Delete failed!");
                }
            }
            case 4 -> {
                System.out.print("Enter Customer ID: ");
                int id = getIntInput();
                Customer c = customerDAO.getCustomerById(id);
                if (c != null) {
                    System.out.println("ID: " + c.getCustomerId() + " | Name: " + c.getCustomerName() + 
                                       " | Phone: " + c.getPhone() + " | Email: " + c.getEmail() + " | City: " + c.getCity());
                } else {
                    System.out.println("Customer not found.");
                }
            }
            case 5 -> {
                List<Customer> list = customerDAO.getAllCustomers();
                System.out.println("\n--- All Customers ---");
                for (Customer c : list) {
                    System.out.println("ID: " + c.getCustomerId() + " | Name: " + c.getCustomerName() + 
                                       " | Phone: " + c.getPhone() + " | City: " + c.getCity());
                }
            }
        }
    }

    // ------------------- 2. PRODUCT MANAGEMENT -------------------
    private static void productMenu() {
        System.out.println("\n--- Product Management ---");
        System.out.println("1. Add Product");
        System.out.println("2. Update Product");
        System.out.println("3. Delete Product");
        System.out.println("4. Search Product by ID");
        System.out.println("5. View All Products");
        System.out.print("Choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> {
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Category: ");
                String category = scanner.nextLine();
                System.out.print("Enter Price: ");
                double price = getDoubleInput();
                System.out.print("Enter Stock: ");
                int stock = getIntInput();

                if (productDAO.addProduct(new Product(name, category, price, stock))) {
                    System.out.println("Product added successfully!");
                } else {
                    System.out.println("Failed to add product.");
                }
            }
            case 2 -> {
                System.out.print("Enter Product ID to update: ");
                int id = getIntInput();
                System.out.print("Enter New Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter New Category: ");
                String category = scanner.nextLine();
                System.out.print("Enter New Price: ");
                double price = getDoubleInput();
                System.out.print("Enter New Stock: ");
                int stock = getIntInput();

                if (productDAO.updateProduct(new Product(id, name, category, price, stock))) {
                    System.out.println("Product updated!");
                } else {
                    System.out.println("Update failed!");
                }
            }
            case 3 -> {
                System.out.print("Enter Product ID to delete: ");
                int id = getIntInput();
                if (productDAO.deleteProduct(id)) {
                    System.out.println("Product deleted!");
                } else {
                    System.out.println("Delete failed!");
                }
            }
            case 4 -> {
                System.out.print("Enter Product ID: ");
                int id = getIntInput();
                Product p = productDAO.getProductById(id);
                if (p != null) {
                    System.out.println("ID: " + p.getProductId() + " | Name: " + p.getProductName() + 
                                       " | Price: $" + p.getPrice() + " | Stock: " + p.getStock());
                } else {
                    System.out.println("Product not found.");
                }
            }
            case 5 -> {
                List<Product> list = productDAO.getAllProducts();
                System.out.println("\n--- All Products ---");
                for (Product p : list) {
                    System.out.println("ID: " + p.getProductId() + " | Name: " + p.getProductName() + 
                                       " | Cat: " + p.getCategory() + " | Price: $" + p.getPrice() + " | Stock: " + p.getStock());
                }
            }
        }
    }

    // ------------------- 3. ORDER MANAGEMENT -------------------
    private static void orderMenu() {
        System.out.println("\n--- Order Management ---");
        System.out.print("Enter Customer ID placing the order: ");
        int customerId = getIntInput();

        int orderId = orderDAO.createOrder(customerId);
        if (orderId == -1) {
            System.out.println("Failed to create order. Check if Customer ID exists.");
            return;
        }

        System.out.println("Order Created! Order ID: " + orderId);
        boolean addingItems = true;

        while (addingItems) {
            System.out.print("Enter Product ID to purchase: ");
            int productId = getIntInput();
            Product p = productDAO.getProductById(productId);

            if (p == null) {
                System.out.println("Invalid Product ID!");
                continue;
            }

            System.out.print("Enter Quantity: ");
            int qty = getIntInput();

            if (qty > p.getStock()) {
                System.out.println("Not enough stock! Available stock: " + p.getStock());
                continue;
            }

            if (orderDAO.addOrderItem(orderId, productId, qty, p.getPrice())) {
                System.out.println("Added to order!");
            } else {
                System.out.println("Failed to add item to order.");
            }

            System.out.print("Add another item? (y/n): ");
            String ans = scanner.nextLine();
            if (!ans.equalsIgnoreCase("y")) {
                addingItems = false;
            }
        }
        System.out.println("Order #" + orderId + " completed!");
    }

    // ------------------- 4. REPORTS -------------------
    private static void reportsMenu() {
        System.out.println("\n--- Reports ---");
        System.out.println("1. Total Sales");
        System.out.println("2. Best Selling Product");
        System.out.println("3. Customer Purchase Report (INNER JOIN)");
        System.out.println("4. Customers Without Orders (LEFT JOIN)");
        System.out.println("5. Top Customers (GROUP BY, SUM)");
        System.out.print("Choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> System.out.println("\nTotal Sales Revenue: $" + orderDAO.getTotalSales());
            case 2 -> orderDAO.getBestSellingProduct();
            case 3 -> orderDAO.getCustomerPurchaseReport();
            case 4 -> orderDAO.getCustomersWithoutOrders();
            case 5 -> orderDAO.getTopCustomers();
            default -> System.out.println("Invalid report choice!");
        }
    }

    // Helper functions for safe user input
    private static int getIntInput() {
        try {
            int num = Integer.parseInt(scanner.nextLine());
            return num;
        } catch (Exception e) {
            return -1;
        }
    }

    private static double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (Exception e) {
            return 0.0;
        }
    }
}