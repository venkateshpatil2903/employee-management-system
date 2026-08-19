# Employee Management System

A full-stack Employee Management System built using Spring Boot, MySQL, JPA, Hibernate, HTML, CSS, and JavaScript.

## 🌐 Live Demo

https://employee-management-system-9w7n.onrender.com

## 📸 Screenshots

### Dashboard

![Dashboard](screenshots/dashboard.png)

### Employee Management

![Employees](screenshots/employees.png)

### Department Management

![Departments](screenshots/departments.png)
## 🚀 Features

- Employee CRUD operations
- Department management
- Search employees
- Filter employees by department
- Employee and department relationships
- REST APIs
- DTO-based request and response handling
- Global exception handling
- Input validation
- Responsive dashboard
- Cloud MySQL database
- Docker-based deployment
- Online deployment using Render

## 🛠️ Technologies Used

### Backend
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs
- Maven

### Database
- MySQL
- Aiven Cloud MySQL

### Frontend
- HTML5
- CSS3
- JavaScript

### Deployment
- Docker
- Render
- GitHub

## 📁 Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/example/employee_management/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── exception/
│   │       ├── mapper/
│   │       ├── repository/
│   │       └── service/
│   │
│   └── resources/
│       ├── static/
│       └── application.properties
│
├── test/
│
├── Dockerfile
├── pom.xml
└── README.md