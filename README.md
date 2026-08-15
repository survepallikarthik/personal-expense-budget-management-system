# 💰 Personal Expense & Budget Management System

A full-stack personal finance management application that helps users track income, manage expenses, set monthly budgets, and monitor their financial health through an interactive dashboard.

## 🚀 Features

### 🔐 User Authentication
- User registration
- User login
- Email validation
- Password validation
- Logout
- User ID stored using browser localStorage

### 💸 Expense Management
- Add expenses
- Edit expenses
- Delete expenses
- View expense history
- Search expenses
- Filter expenses by category

### 💵 Income Management
- Add income
- Edit income
- Delete income
- View income history
- Track different income sources

### 📊 Budget Management
- Set monthly budget
- Update monthly budget
- View budget
- Track amount spent
- Track remaining budget
- Budget progress indicator
- 80% budget warning
- Budget exceeded warning

### 📈 Dashboard
- Total income
- Total expenses
- Current balance
- Monthly budget
- Remaining budget
- Recent transactions
- Category-wise expense analysis

### 📑 Reports
- Category-wise expense summary
- Monthly income
- Monthly expenses
- Savings
- Savings percentage
- Visual expense charts

### 🛡️ Validation & Error Handling
- Required field validation
- Email validation
- Amount validation
- Global exception handling
- User-friendly error messages

---

## 🛠️ Technologies Used

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs
- Maven

### Database
- MySQL

### Frontend
- HTML5
- CSS3
- Java Script
- Vanilla JavaScript
- Fetch API
- Responsive UI

### Tools
- IntelliJ IDEA
- Git
- GitHub
- Postman

---

## 🏗️ Project Architecture

```text
PersonalExpenseManagement
│
├── src
│   └── main
│       ├── java
│       │   └── com.example.personalexpensemanagement
│       │       │
│       │       ├── controller
│       │       │   ├── AuthController.java
│       │       │   ├── ExpenseController.java
│       │       │   ├── IncomeController.java
│       │       │   ├── BudgetController.java
│       │       │   └── DashboardController.java
│       │       │
│       │       ├── dto
│       │       │   ├── LoginRequest.java
│       │       │   ├── RegisterRequest.java
│       │       │   ├── ExpenseRequest.java
│       │       │   ├── IncomeRequest.java
│       │       │   ├── BudgetRequest.java
│       │       │   └── DashboardResponse.java
│       │       │
│       │       ├── entity
│       │       │   ├── User.java
│       │       │   ├── Expense.java
│       │       │   ├── Income.java
│       │       │   └── Budget.java
│       │       │
│       │       ├── repository
│       │       │   ├── UserRepository.java
│       │       │   ├── ExpenseRepository.java
│       │       │   ├── IncomeRepository.java
│       │       │   └── BudgetRepository.java
│       │       │
│       │       ├── service
│       │       │   ├── AuthService.java
│       │       │   ├── ExpenseService.java
│       │       │   ├── IncomeService.java
│       │       │   └── BudgetService.java
│       │       │
│       │       └── exception
│       │           └── GlobalExceptionHandler.java
│       │
│       └── resources
│           ├── application.properties
│           └── static
│               ├── index.html
│               ├── style.css
│               └── script.js
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
