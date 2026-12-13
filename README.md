# ☕ Java OOP Lab

A collection of Java Object-Oriented Programming (OOP) projects developed to practice and demonstrate core software engineering, design patterns, and object-oriented design principles.

This repository contains hands-on implementations of real-world systems that strengthen concepts such as encapsulation, inheritance, abstraction, polymorphism, composition, validation, exception handling, SOLID principles, dependency injection, and business logic design.

---

## 📚 Projects 

### 1. Bank Account Management System

A simple banking application that provides secure account management functionality.

**Features**

- Account Creation with Validation
- Deposit and Withdrawal Operations
- Balance Management
- Account Holder Information Updates
- Exception Handling for Invalid Operations

**Concepts Covered**

- Classes and Objects
- Encapsulation
- Constructors
- Getter and Setter Methods
- Validation
- Exception Handling

---

### 2. Employee Salary Management System

A payroll management application supporting multiple employee types and salary calculations.

**Features**

- Full-Time Employee Management
- Sales Employee Management
- Bonus Calculation
- Commission Calculation
- Salary Processing through Polymorphism

**Concepts Covered**

- Inheritance
- Method Overriding
- Polymorphism
- Encapsulation
- Constructors
- Validation
- Exception Handling

---

### 3. Payment Processing System

A payment processing application that demonstrates abstraction and runtime polymorphism through multiple payment methods.

**Features**

- Credit Card Payments
- UPI Payments
- Abstract Payment Interface
- Runtime Polymorphism
- Secure Validation Logic
- Exception Handling

**Concepts Covered**

- Abstraction
- Abstract Classes
- Abstract Methods
- Inheritance
- Method Overriding
- Runtime Polymorphism
- Encapsulation
- Constructors
- Validation
- Exception Handling

---

### 4. Food Delivery Order Processor

A complete food ordering and billing system that validates customer orders, calculates bills, applies discounts, manages delivery charges, and generates detailed receipts.

**Features**

- Order Validation
- Customer Information Validation
- Item Validation
- Discount Calculation
- Delivery Fee Management
- Receipt Generation
- Bill Computation
- Exception Handling

**Business Rules**

- 10% Discount on Orders Above ₹1000
- Free Delivery on Orders Above ₹500
- Delivery Fee of ₹40 Otherwise
- Automatic Bill Generation with Rounded Monetary Values

**Concepts Covered**

- Classes and Objects
- Encapsulation
- Composition
- Collections Framework (`List`)
- Validation
- Exception Handling
- Business Logic Design
- Immutable Data Structures
- Separation of Concerns
- StringBuilder

---

### 5. Discount Calculation System

A pricing and discount management application that validates inputs, applies discount rules, and calculates final payable amounts. 

**Features**

- Discount Percentage Calculation
- Input Validation
- Price Computation
- Business Rule Enforcement
- Exception Handling

**Concepts Covered**

- Classes and Objects
- Encapsulation
- Validation
- Business Logic Design
- Exception Handling
- Clean Code Practices

---

### 6. Document Export System

A flexible document export system demonstrating SOLID principles through multiple export formats and capabilities.

**Features**

- PDF Export
- CSV Export
- JSON Export
- Document Preview
- Document Encryption
- Dependency Injection
- Validation

**Concepts Covered**

- Interface Segregation Principle (ISP)
- Dependency Inversion Principle (DIP)
- Interfaces
- Runtime Polymorphism
- Dependency Injection
- Clean Architecture
- SOLID Principles

---

### 7. Design Logistics Fleet Management System

A logistics management application that coordinates multiple delivery partners through a common interface-driven architecture.

The system demonstrates how abstraction and runtime polymorphism can be used to manage different delivery modes such as bikes, trucks, and drones while keeping the service layer independent of implementation details.

**Features**

- Multiple Delivery Partner Support
- Bike Delivery
- Truck Delivery
- Drone Delivery
- Fleet Assignment Workflow
- Interface-Based Architecture
- Runtime Polymorphism
- Extensible Fleet Design

**Concepts Covered**

- Interfaces
- Abstraction
- Runtime Polymorphism
- Method Overriding
- Loose Coupling
- Dependency Inversion Principle (DIP)
- Interface-Based Design
- SOLID Principles

---

### 8. Online Shopping Workflow System

A complete online shopping workflow application that coordinates payment processing, customer notifications, delivery assignment, and invoice generation through a clean interface-based architecture.

**Features**

- Order Creation and Management
- Credit Card Payment Processing
- UPI Payment Processing
- Email Notifications
- SMS Notifications
- Delivery Assignment
- Invoice Generation
- Interface-Based Service Architecture
- Dependency Injection
- Runtime Polymorphism

**Concepts Covered**

- Encapsulation
- Interfaces
- Abstraction
- Runtime Polymorphism
- Method Overriding
- Dependency Injection
- Loose Coupling
- SOLID Principles
- Service-Oriented Design

---

### 9. Multi-Channel Alert System

A Java-based alert management system that delivers notifications through multiple communication channels while maintaining a complete delivery history.

The project demonstrates the practical implementation of Object-Oriented Programming concepts such as Interfaces, Abstraction, Encapsulation, Polymorphism, and Dependency Injection.

**Features**

- Send Alerts Through Multiple Communication Channels
- Email Notifications
- SMS Notifications
- Push Notifications
- Common Notification Interface
- Notification History Management
- Encapsulation of Alert Records
- Runtime Polymorphism
- Dependency Injection
- Extensible Notification Architecture

**Project Structure**

```text
NotificationSender (Interface)
│
├── EmailNotification
├── SMSNotification
└── PushNotification
│
├── NotificationService
└── NotificationHistory
```

**Example Outputs**

```text
EMAIL sent to codechef@gmail.com: Order Placed

SMS sent to 9876543210: OTP Generated

PUSH sent to DEVICE_101: Payment Successful
```

**Notification History**

```text
=== Notification History ===

EMAIL -> codechef@gmail.com
SMS -> 9876543210
PUSH -> DEVICE_101
```

**Concepts Covered**

- Interfaces
- Abstraction
- Encapsulation
- Runtime Polymorphism
- Method Overriding
- Dependency Injection
- Service-Oriented Design
- Loose Coupling
- Collections Framework (ArrayList)
- SOLID Principles
- Clean Architecture

**Future Enhancements**

- WhatsApp Notifications
- Telegram Notifications
- Slack Notifications
- Alert Priority Levels
- Scheduled Notifications
- Database Integration
- User Authentication

---
## 📂 Repository Structure

```text
Java-OOP-Lab
│
├── 1.Bank Account Management System
│   ├── BankAccount.java
│   ├── BankAccountDemo.java
│   └── README.md
│
├── 2.Employee Salary Management System
│   ├── Codechef.java
│   └── README.md
│
├── 3.Payment Processing System
│   ├── Payment.java
│   ├── CreditCardPayment.java
│   ├── UpiPayment.java
│   ├── Main.java
│   └── README.md
│
├── 4.Food Delivery Order Processor
│   ├── Codechef.java
│   └── README.md
│
├── 5.Discount Calculation System
│   ├── Codechef.java
│   └── README.md
│
├── 6.Document Export System
│   ├── Codechef.java
│   └── README.md
│
├── 7.Design Logistics Fleet Management System
│   ├── Codechef.java
│   └── README.md
│
├── 8.Online Shopping Workflow System
│   ├── Codechef.java
│   └── README.md
│
├── 9.Multi-Channel Alert System
│   ├── Codechef.java
│   └── README.md
│
└── README.md
```

---

## 🎯 Topics Covered

This repository covers a wide range of Java and Software Engineering concepts:

- Object-Oriented Programming (OOP)
- Classes and Objects
- Encapsulation
- Inheritance
- Abstraction
- Interfaces
- Abstract Classes
- Abstract Methods
- Polymorphism
- Runtime Polymorphism
- Method Overriding
- Constructors
- Composition
- Collections Framework
- Validation Techniques
- Exception Handling
- Business Logic Design
- Dependency Injection
- Interface-Based Design
- Loose Coupling
- SOLID Principles
- Dependency Inversion Principle (DIP)
- Interface Segregation Principle (ISP)
- Clean Architecture
- Clean Code Practices
- Notification System Design
- Service-Oriented Architecture
- Message Delivery Workflow Design
- Multi-Channel Communication Systems

---

## 🛠️ Technologies Used

- Java
- Git
- GitHub

---

## 🌱 Learning Goals

This repository is maintained as part of my Java and Software Engineering learning journey.

The primary objective is to gain hands-on experience with:

- Object-Oriented Design
- Real-World Business Logic
- SOLID Principles
- Design Patterns
- Exception Handling
- Input Validation
- Dependency Injection
- Clean and Maintainable Code
- Scalable Software Architecture

Each project focuses on a different aspect of software development while reinforcing fundamental Java concepts and software engineering principles.

---

## 👨‍💻 Author

**Saurabh Kumar**

- B.Tech Information Technology Student
- Competitive Programmer
- Java & OOP Learner

**GitHub:**  
🔗 https://github.com/saurabh2413001

---

## ⭐ Purpose of This Repository

This repository serves as a structured collection of Java projects designed to strengthen object-oriented programming fundamentals and software design skills.

The goal is not only to learn Java syntax but also to apply industry-standard design principles such as SOLID, dependency injection, abstraction, polymorphism, interface-based design, and clean architecture while building practical, real-world systems.

The projects are intentionally designed to simulate real business scenarios, helping bridge the gap between academic learning and professional software development. By working through these implementations, developers can gain valuable experience in writing maintainable, scalable, and reusable Java applications.
