# 🚀 Job Portal Application

A full-stack Job Portal Web Application built using Spring Boot (Backend) and React (Frontend).
This application allows users to explore jobs, apply for jobs, manage profiles, and provides role-based access.

---

## 🧩 Tech Stack

### Backend
- Java 17+
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA
- Hibernate
- MySQL
- Maven

### Frontend
- React.js
- Axios
- HTML, CSS, JavaScript

### DevOps
- Docker
- AWS

---

## ✨ Features

### Authentication
- User Registration & Login
- JWT Authentication
- Role-based access

### Job Management
- Create / Update / Delete Jobs
- Search Jobs

### Job Application
- Apply Jobs
- Save Jobs

### User Profile
- Profile Management
- Resume Upload

### Security
- Spring Security
- CSRF Protection
- Password Encryption

---

## 📡 Observability
- Actuator
- Logging & Metrics

---

## ☁️ Deployment
- AWS RDS
- AWS Elastic Beanstalk

---

## 🌳 Git Workflow

main → prod  
qa → testing  
dev → development  
feature/* → new features  

Flow:
feature → dev → qa → main

---

## 🧪 Run Project

Backend:
mvn spring-boot:run

Frontend:
npm start

---

## 🐳 Docker MySQL

docker run -p 3306:3306 \
--name=jobportaldb \
-e MYSQL_ROOT_PASSWORD=root \
-e MYSQL_DATABASE=jobportal \
-d mysql

---

## 👨‍💻 Author
Vinay
