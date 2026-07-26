# SmartMart Sales & Inventory Management System

## Overview
SmartMart is a Java console application that integrates with MySQL via JDBC to manage store customers, product inventory, order transactions, and generate analytical business reports.

## Project Structure
- `src/` - Contains Java source code organized into layered architecture (Model, DAO, Services, Utilities).
- `database.sql` - SQL script containing table creations, constraints, and initial seed data.
- `screenshots/` - Program execution and output screen captures.

## Features
- **Customer Management**: Add, view, search, and manage customer records.
- **Product Management**: Manage stock levels, item categories, and pricing.
- **Order Processing**: Create orders with multi-item capability and auto-calculate totals.
- **Analytical Reports**: Includes Total Sales, Best Selling Product, Customer Purchase Report (INNER JOIN), Customers Without Orders (LEFT JOIN), and Top Customers (GROUP BY/SUM).

## Database Architecture
The database schema consists of four relational tables:
- `Customers` (customer_id, customer_name, phone, email, city)
- `Products` (product_id, product_name, category, price, stock)
- `Orders` (order_id, customer_id, order_date)
- `Order_Items` (item_id, order_id, product_id, quantity, price)

## Setup and Execution Instructions
1. Clone this repository to your local machine:
   ```bash
   git clone <YOUR_REPOSITORY_LINK>