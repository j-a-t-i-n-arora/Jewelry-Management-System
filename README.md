# 💎 Shree Shyam Jewellers - POS & Inventory Management System

A robust, terminal-based Point-of-Sale (POS) and inventory management system designed specifically for a retail jewelry business. 

This project was built to replace manual ledger keeping with a secure, automated digital database. It handles daily inventory tracking, secure transaction processing, and dynamic market valuations.

## 🚀 Key Features
* **Live Market Valuation:** Dynamically calculates the current raw metal value of inventory based on daily inputted Gold and Silver market rates.
* **Secure Sales Ledger (ACID Transactions):** Utilizes strict DBMS commit/rollback transaction protocols. If a system crash occurs during a sale, the database rolls back to prevent inventory mismatch or phantom sales.
* **Low Stock Automated Alerts:** Scans the database and immediately alerts the manager if any item's stock falls below critical thresholds.
* **Full CRUD Functionality:** Allows users to smoothly Create, Read, Update, and Delete inventory items via an interactive Java console interface.

## 💻 Tech Stack
* **Language:** Java (JDK 21)
* **Database:** MySQL
* **Integration:** JDBC (Java Database Connectivity) API
* **Architecture:** 3-Tier Layered Architecture (Presentation, Business Logic, Data Access)

## 🗄️ Database Schema
The system utilizes a relational database with foreign key constraints to ensure data integrity.
1. `inventory`: Stores item details (`item_id`, `item_name`, `weight_grams`, `price`, `stock_quantity`, `origin`).
2. `sales_ledger`: Logs every transaction (`sale_id`, `item_id`, `quantity_sold`, `total_price_inr`, `sale_date`).

## ⚙️ How to Run Locally
1. Ensure you have **Java JDK** and **MySQL Server** installed.
2. Clone this repository to your local machine:
   `git clone https://github.com/j-a-t-i-n-arora/Jewelry-Management-System.git`
3. Open your MySQL client and run the SQL commands found in the setup section to create the `shree_shyam_db` database and required tables.
4. Download the `mysql-connector-j` `.jar` file and add it to your project's referenced libraries.
5. Update the `DatabaseConnection.java` file with your local MySQL root password.
6. Run `Main.java` to launch the interactive terminal menu.