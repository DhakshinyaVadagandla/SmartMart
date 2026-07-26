CREATE DATABASE IF NOT EXISTS smartmart_db;
USE smartmart_db;

-- 1. Customers Table
CREATE TABLE IF NOT EXISTS Customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    email VARCHAR(100) UNIQUE,
    city VARCHAR(50)
);

-- 2. Products Table
CREATE TABLE IF NOT EXISTS Products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    price DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL DEFAULT 0
);

-- 3. Orders Table
CREATE TABLE IF NOT EXISTS Orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES Customers(customer_id) ON DELETE CASCADE
);

-- 4. Order_Items Table
CREATE TABLE IF NOT EXISTS Order_Items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES Orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES Products(product_id)
);

-- Sample Data Insertion
INSERT INTO Customers (customer_name, phone, email, city) VALUES 
('Alice Smith', '9876543210', 'alice@gmail.com', 'New York'),
('Bob Jones', '9123456789', 'bob@yahoo.com', 'Chicago'),
('Charlie Brown', '9988776655', 'charlie@gmail.com', 'Seattle');

INSERT INTO Products (product_name, category, price, stock) VALUES 
('Laptop', 'Electronics', 1200.00, 10),
('Mouse', 'Electronics', 25.00, 50),
('Coffee Mug', 'Kitchenware', 12.50, 100);