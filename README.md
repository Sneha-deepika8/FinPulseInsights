# 💳 FinPulseInsights - Banking Web Application

A complete, interview-ready **Java Full Stack Banking Web Application** built with **Spring Boot** and modern web technologies. FinPulseInsights provides a secure and user-friendly digital banking platform with role-based access for **Customers**, **Employees**, and **Administrators**. It includes secure authentication, account management, fund transfers, transaction tracking, user management, and an interactive dashboard designed to simulate real-world banking operations.

# 🚀 Technology Stack

- **Java 17** – Core Programming Language
- **Spring Boot 3.x** – Backend Framework
- **Spring MVC** – MVC Architecture
- **Spring Security** – Authentication & Authorization
- **Spring Data JPA** – Database Access
- **Hibernate** – ORM Framework
- **MySQL 8** – Relational Database
- **Thymeleaf** – Server-Side Template Engine
- **HTML5** – Structure
- **CSS3** – Styling
- **JavaScript (ES6)** – Client-Side Functionality
- **Bootstrap 5** – Responsive UI Framework
- **Maven** – Dependency Management
- **Lombok** – Boilerplate Code Reduction

---

# ✨ Features

## 🌐 Landing Website

- Responsive Landing Page
- Home Page
- About Us
- Services
- Features
- FAQ
- Contact Page
- Modern Banking UI

---

## 👤 Customer Module

- Customer Registration
- Secure Login
- Customer Dashboard
- Profile Management
- Password Change
- Multiple Account Types
  - Savings Account
  - Current Account
  - Fixed Deposit Account
- Deposit Money
- Withdraw Money
- Transfer Funds
- Beneficiary Management
- View Transaction History
- Search Transactions
- Real-Time Notifications

---

## 👨‍💼 Employee Module

- Employee Login
- Employee Dashboard
- View Customers
- Search Customers
- Verify Customer Accounts
- View Customer Transactions
- Assist Banking Operations

---

## 👨‍💻 Admin Module

- Secure Admin Dashboard
- Dashboard Statistics
- User Management
- Customer Management
- Employee Management
- Add New Employees
- Manage Bank Accounts
- Monitor Transactions
- Audit Logs
- Activate/Deactivate Users

---

# 📂 Project Structure

```text
src/
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── config/
├── security/
├── exception/
├── templates/
├── static/
└── resources/
```

---

# 🛠 Project Setup

## Prerequisites

- Java 17 or later
- Maven 3.x
- MySQL 8
- Eclipse

---

## Installation

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/FinPulseInsights.git
cd FinPulseInsights
```

### 2. Create Database

```sql
CREATE DATABASE finpulse_db;
```

### 3. Configure Database

Update the `application.properties` file.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/finpulse_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the main application class from your IDE.

---

# 🔐 User Roles

### Admin

- Dashboard Analytics
- Manage Users
- Manage Employees
- Manage Customers
- Manage Accounts
- View Transactions
- Audit Logs

### Employee

- Customer Verification
- Customer Support
- View Accounts
- View Transactions

### Customer

- Registration & Login
- Profile Management
- Account Management
- Deposit & Withdraw
- Fund Transfer
- Transaction History

---

# 📊 Database Tables

- users
- roles
- user_roles
- accounts
- transactions
- beneficiaries
- cards
- notifications
- loans
- loan_payments
- bill_payments
- fixed_deposits
- financial_goals
- audit_logs
- upi_transactions

---

# 📸 Screenshots

Add screenshots of:

- Landing Page
- Login Page
- Customer Dashboard
- Employee Dashboard
- Admin Dashboard
- Account Management
- Transaction History
- User Management
- Audit Logs

---

# 🎯 Future Enhancements

- UPI Payments
- QR Code Payments
- Loan Management
- Budget Planner
- Expense Tracker
- Credit Score Module
- Email Notifications
- REST APIs
- JWT Authentication
- Docker Deployment
- Cloud Deployment

---

# 👩‍💻 Author

**Snehadeepika Sangireddy**

Java Full Stack Developer | Spring Boot Developer
