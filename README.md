# 💰 Personal Expense Tracker

A full-stack Personal Expense Tracker application developed using **Spring Boot, React, and MySQL**. This application helps users manage their daily expenses by creating, viewing, updating, and deleting expense records.

## 🚀 Technologies Used

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- RESTful APIs
- Maven

### Frontend
- React.js
- JavaScript
- HTML5
- CSS3

### Database
- MySQL

### Tools
- Spring Tool Suite (STS)
- MySQL Workbench
- Postman
- Git & GitHub
- Visual Studio Code

## ✨ Features

- Create a new expense.
- Retrieve all expenses.
- Retrieve an expense by ID.
- Retrieve expenses by category.
- Update existing expense details.
- Delete an expense.
- Store expense information in a MySQL database.
- Communicate between React frontend and Spring Boot backend using REST APIs.

## 📋 Expense Details

Each expense contains the following information:

| Field | Description |
|---|---|
| expenseId | Unique expense ID |
| title | Expense title |
| description | Expense description |
| amount | Expense amount |
| category | Expense category |
| paymentMode | Payment method |
| expenseDate | Date of expense |
| merchantName | Merchant name |
| location | Expense location |

## 🔗 REST API Endpoints

Base URL: `http://localhost:7777/expense`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a new expense |
| GET | `/getExpenses` | Retrieve all expenses |
| GET | `/getExpense/{expenseId}` | Retrieve expense by ID |
| GET | `/getExpense/cat/{category}` | Retrieve expenses by category |
| PUT | `/update/{expenseId}` | Update an expense |
| DELETE | `/del/{expenseId}` | Delete an expense |
| GET | `/hello` | Test API |

## 🗄️ Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE sbdata;
```

Configure `application.properties`:

```properties
spring.application.name=expensetracker

server.port=7777

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/sbdata
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_PASSWORD` with your MySQL password.

## ⚙️ How to Run the Backend

1. Clone the repository.
2. Open the Spring Boot project in STS or Eclipse.
3. Configure MySQL database credentials.
4. Update Maven dependencies.
5. Run `ExpensetrackerApplication.java` as a Spring Boot application.
6. Backend server starts at:

```text
http://localhost:7777
```

## ⚛️ How to Run the React Frontend

1. Navigate to the React frontend folder.
2. Install dependencies:

```bash
npm install
```

3. Start the React application:

```bash
npm run dev
```

4. Open the frontend URL displayed in your terminal.

The React frontend communicates with the Spring Boot backend through REST APIs.

## 🧪 API Testing

REST APIs can be tested using Postman.

Example POST request:

`POST http://localhost:7777/expense/create`

Request Body:

```json
{
  "title": "Shopping",
  "description": "Purchased a new shirt",
  "amount": 899.00,
  "category": "Shopping",
  "paymentMode": "Credit Card",
  "expenseDate": "2026-12-03",
  "merchantName": "Max Fashion",
  "location": "Secunderabad"
}
```

## 📁 Project Architecture

```text
expensetracker
│
├── src/main/java
│   └── com.vcube.expensetracker
│       │
│       ├── controller
│       │   └── ExpenseController.java
│       │
│       ├── model
│       │   └── ExpenseTracker.java
│       │
│       ├── repo
│       │   └── ExpenseTrackerRepo.java
│       │
│       ├── service
│       │   ├── ExpenseTrackerService.java
│       │   └── ExpenseTrackerServiceImpl.java
│       │
│       └── ExpensetrackerApplication.java
│
└── src/main/resources
    └── application.properties
```

## 🎯 Project Objective

The main objective of this project is to develop a simple and efficient expense management application using Spring Boot REST APIs, React, and MySQL while understanding CRUD operations, layered architecture, database integration, and frontend-backend communication.

## 👩‍💻 Author

**Pallerla Shivani**

Java Full Stack Developer | Fresher
