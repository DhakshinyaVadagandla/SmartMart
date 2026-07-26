package dao;

import db.DBConnection;
import java.sql.*;

public class OrderDAO {

    // 1. Create a new Order (returns generated order_id)
    public int createOrder(int customerId) {
        String sql = "INSERT INTO Orders (customer_id) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, customerId);
            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // 2. Add Item to Order and update product stock
    public boolean addOrderItem(int orderId, int productId, int quantity, double price) {
        String insertItemSQL = "INSERT INTO Order_Items (order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";
        String updateStockSQL = "UPDATE Products SET stock = stock - ? WHERE product_id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false); // Start transaction

            try (PreparedStatement itemStmt = conn.prepareStatement(insertItemSQL);
                 PreparedStatement stockStmt = conn.prepareStatement(updateStockSQL)) {

                itemStmt.setInt(1, orderId);
                itemStmt.setInt(2, productId);
                itemStmt.setInt(3, quantity);
                itemStmt.setDouble(4, price);
                itemStmt.executeUpdate();

                stockStmt.setInt(1, quantity);
                stockStmt.setInt(2, productId);
                stockStmt.executeUpdate();

                conn.commit(); // Commit transaction
                return true;
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 3. REPORT: Total Sales
    public double getTotalSales() {
        String sql = "SELECT SUM(quantity * price) AS total FROM Order_Items";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    // 4. REPORT: Best Selling Product
    public void getBestSellingProduct() {
        String sql = "SELECT p.product_name, SUM(oi.quantity) AS total_qty " +
                     "FROM Order_Items oi JOIN Products p ON oi.product_id = p.product_id " +
                     "GROUP BY p.product_id, p.product_name ORDER BY total_qty DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("Best Selling Product: " + rs.getString("product_name") +
                                   " | Total Sold: " + rs.getInt("total_qty"));
            } else {
                System.out.println("No sales data available yet.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. REPORT: Customer Purchase Report (INNER JOIN)
    public void getCustomerPurchaseReport() {
        String sql = "SELECT c.customer_name, o.order_id, oi.quantity, oi.price " +
                     "FROM Customers c " +
                     "INNER JOIN Orders o ON c.customer_id = o.customer_id " +
                     "INNER JOIN Order_Items oi ON o.order_id = oi.order_id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Customer Purchase Report ---");
            while (rs.next()) {
                System.out.println("Customer: " + rs.getString("customer_name") +
                                   " | Order ID: " + rs.getInt("order_id") +
                                   " | Qty: " + rs.getInt("quantity") +
                                   " | Price: " + rs.getDouble("price"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6. REPORT: Customers Without Orders (LEFT JOIN)
    public void getCustomersWithoutOrders() {
        String sql = "SELECT c.customer_name FROM Customers c " +
                     "LEFT JOIN Orders o ON c.customer_id = o.customer_id " +
                     "WHERE o.order_id IS NULL";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Customers Without Orders ---");
            while (rs.next()) {
                System.out.println("Customer: " + rs.getString("customer_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 7. REPORT: Top Customers (GROUP BY, SUM)
    public void getTopCustomers() {
        String sql = "SELECT c.customer_name, SUM(oi.quantity * oi.price) AS total_spent " +
                     "FROM Customers c " +
                     "JOIN Orders o ON c.customer_id = o.customer_id " +
                     "JOIN Order_Items oi ON o.order_id = oi.order_id " +
                     "GROUP BY c.customer_id, c.customer_name ORDER BY total_spent DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Top Spending Customers ---");
            while (rs.next()) {
                System.out.println("Customer: " + rs.getString("customer_name") +
                                   " | Total Spent: $" + rs.getDouble("total_spent"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}