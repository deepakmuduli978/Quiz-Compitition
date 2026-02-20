# 🎯 Quiz Competition System (Java + JDBC + MySQL)

## 📌 Project Overview

The Quiz Competition System is a console-based Java application developed using Core Java and JDBC.  
This project simulates a real-world quiz platform where users can register, log in, and attempt multiple-choice questions stored in a MySQL database.

The system also includes an Admin Panel that allows administrators to add and manage quiz questions dynamically.

---

## 🚀 Key Features

### 👤 User Module
- User Registration  
- Login Authentication  
- Attempt Quiz  
- Automatic Score Calculation  
- Result Display  

### 🛠 Admin Module
- Add New Questions  
- Store Questions in Database  
- Manage Quiz Content  

### 🗄 Database Integration
- MySQL Database Connectivity  
- Secure Queries using PreparedStatement  
- Structured Relational Database  

---

## 🏗 System Architecture

1. Presentation Layer  
   - Console Interface (Main.java)

2. Business Logic Layer  
   - Admin.java  
   - user.java  
   - questions.java  

3. Database Layer  
   - DBconnection.java  

---

## 📂 Project Structure

```
Quiz Competition/
│
├── src/
│   ├── Admin.java
│   ├── DBconnection.java
│   ├── Main.java
│   ├── questions.java
│   └── user.java
│
├── lib/
├── bin/
└── README.md
```

---

## 🛠 Technologies Used

- Java (JDK 8+)  
- JDBC  
- MySQL  
- VS Code  
- Git & GitHub  

---

## ⚙️ Database Setup

```sql
CREATE DATABASE quiz_db;

CREATE TABLE users (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    email VARCHAR(100),
    password VARCHAR(50)
);

CREATE TABLE question (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question VARCHAR(255),
    option1 VARCHAR(100),
    option2 VARCHAR(100),
    option3 VARCHAR(100),
    option4 VARCHAR(100),
    correct_option INT
);
```

---

## ▶️ How To Run

```bash
javac -d bin src/*.java
java -cp bin Main
```

---

## 📈 Learning Outcomes

- Understanding JDBC Connectivity  
- Performing CRUD Operations  
- Handling SQL Exceptions  
- Writing Modular Java Code  
- Database Integration in Java  

---

## 🔮 Future Enhancements

- Add Timer Feature  
- Add Scoreboard  
- Add Categories  
- Convert to GUI (JavaFX / Swing)  
- Develop Web Version  

---

## 👨‍💻 Author

Deepak Muduli  
Aspiring Java Backend Developer  