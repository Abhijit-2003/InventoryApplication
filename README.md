# Inventory Management System API

## 📌 Project Description
This project is a **Spring Boot Inventory Management System API** that provides a backend service for managing products in a warehouse. It supports full CRUD operations, inventory stock management (increase/decrease stock), and advanced features like low-stock alerts. The project follows **industrial best practices** using DTOs, ModelMapper, `ResponseEntity`, layered architecture, and centralized error handling with `@ControllerAdvice`.

---

## ⚙️ Tech Stack
- Java 21  
- Spring Boot 3.x  
- Spring Data JPA  
- MySQL Database  
- ModelMapper  
- Spring Boot Test (`@SpringBootTest`)  
- Maven (build tool)  

---

## 🚀 Setup & Run Instructions

### 1️⃣ Clone the Repository
git clone https://github.com/Abhijit-2003/InventoryApplication.git
cd inventory-management-system


### 2️⃣ Configure Database

Make sure MySQL Workbench/Server is installed and running locally.
Create a database named inventory (or it will auto-create because of createDatabaseIfNotExist=true).

Update your application.properties (already provided in the repo):

spring.datasource.url=jdbc:mysql://localhost:3306/inventory?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=false

# Initialize schema/data from src/main/resources/data.sql
spring.sql.init.mode=always
spring.sql.init.data-locations=classpath:data.sql


## ➡️ This will automatically load 20 sample product entries from data.sql at application startup.

### 3️⃣ Build the Project
mvn clean package

### 4️⃣ Run the Application
mvn spring-boot:run

## ➡️ The server will start at: http://localhost:8080



## 📡 API Endpoints
### Product Management

#### Create Product → POST /api/products

#### Get All Products → GET /api/products

#### Get Product by ID → GET /api/products/{id}

#### Update Product → PUT /api/products/{id}

#### Delete Product → DELETE /api/products/{id}

### Inventory Logic

#### Increase Stock → POST /api/products/{id}/increase?amount=5

#### Decrease Stock → POST /api/products/{id}/decrease?amount=2

### Bonus Feature ✨

#### Low Stock Products → GET /api/products/low-stock


## 🧪 Running Tests

We use Spring Boot Test with @SpringBootTest and @Test annotations.

Run tests:
mvn test


➡️ Test cases cover:

✅ Increasing stock

✅ Decreasing stock

✅ Handling insufficient stock

✅ Invalid stock operations

✅ Product not found scenarios




## 🧰 Postman Collection

To test APIs easily, a Postman collection is included in the repo under /postman/Inventory_Management.postman_collection.json.

Import into Postman:

Open Postman.

Go to Collections → Import.

Select Inventory_Management.postman_collection.json.

Use http://localhost:8080 as the base URL.

### ➡️ All CRUD and stock management requests are pre-configured.

### 📌 Assumptions & Design Choices

#### Stock quantity cannot be negative.

#### Low stock threshold defaults to 0 if not provided.

#### Validation is handled using Jakarta Validation (@Valid).

#### All exceptions are handled via global exception handler returning a structured JSON response.

#### DTOs are used for request/response to decouple API from entity classes.

#### MySQL is used for persistence. (Workbench recommended for inspection.)

#### Initial sample data is auto-loaded from data.sql.


#### ✅ Example Error Response
#### {
####   "timestamp": "2025-09-29T12:34:56.789",
####   "status": 400,
####   "error": "Bad Request",
####   "message": "Insufficient stock. Available: 3, requested: 5"
#### } 



# 👨‍💻 Author
## Abhijit Ghorpade