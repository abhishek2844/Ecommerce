# 🛒 E-commerce Backend (Spring Boot)

## 🚀 Features
- User Registration & Login
- JWT Authentication
- Role-Based Authorization (USER / ADMIN)
- Product Management (CRUD)
- Secure REST APIs
- Global Exception Handling
- Logging

---

## 🧱 Tech Stack
- Java
- Spring Boot
- Spring Security
- JWT (jjwt)
- MySQL
- Maven

---

## 🔐 Authentication Flow
1. User logs in
2. JWT token is generated
3. Token is sent in Authorization header
4. JwtFilter validates token
5. Access granted based on role

---

## 📦 APIs

### 👤 User APIs
- POST /users/register
- POST /users/login

### 🛒 Product APIs
- POST /products (ADMIN)
- GET /products (USER + ADMIN)
- PUT /products/{id} (ADMIN)
- DELETE /products/{id} (ADMIN)

---

## 🧪 Testing
Tested using Postman with JWT tokens

---

## 📌 Status
✔ User Module Completed  
✔ Security (JWT + Roles) Implemented  
✔ Product Module (CRUD) Completed  
🚧 Order Module (In Progress)

---

## 👨‍💻 Author
Abhishek Singh
