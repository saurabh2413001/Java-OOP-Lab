# 🛒 Online Shopping Workflow System

A Java Object-Oriented Programming (OOP) project that simulates the complete workflow of an online shopping platform.

The system demonstrates how multiple business services such as payment processing, notification delivery, invoice generation, and product delivery can collaborate through abstraction, interfaces, polymorphism, and dependency injection.

This project is designed to showcase clean software architecture principles while implementing a real-world order processing workflow.

---

## 📚 Project Overview

The Online Shopping Workflow System manages the complete lifecycle of a customer order.

Starting from order placement, the system:

- Processes payments
- Sends customer notifications
- Assigns delivery partners
- Generates invoices
- Coordinates the entire workflow through a centralized service layer

The design follows interface-based architecture, making the system highly extensible and loosely coupled.

---

## ✨ Features

- Order Creation and Management
- Credit Card Payment Processing
- UPI Payment Processing
- Email Notifications
- SMS Notifications
- Delivery Assignment
- Invoice Generation
- Runtime Polymorphism
- Dependency Injection
- Interface-Based Design

---

## 🏗️ Architecture Components

### Order

Represents customer order information.

**Attributes**

- Order ID
- Product Name
- Order Amount

---

### Payment Processing Module

Provides support for multiple payment methods through a common interface.

#### Supported Payment Methods

- Credit Card Payment
- UPI Payment

**Features**

- Common Payment Interface
- Runtime Payment Selection
- Easy Extension for New Payment Methods

---

### Notification Module

Handles customer communication through multiple notification channels.

#### Supported Notification Methods

- Email Notification
- SMS Notification

**Features**

- Notification Abstraction
- Pluggable Notification Providers
- Runtime Notification Selection

---

### Delivery Module

Assigns delivery partners for shipping products.

#### Supported Delivery Partners

- Bike Delivery Partner

**Features**

- Delivery Abstraction
- Extensible Fleet Design
- Interface-Based Delivery Assignment

---

### Invoice Generator

Creates order summaries and invoices after successful order processing.

**Invoice Includes**

- Order ID
- Product Name
- Amount

---

### Order Service

Acts as the central coordinator of the application.

**Workflow**

1. Process Payment
2. Send Notification
3. Assign Delivery Partner
4. Generate Invoice
5. Display Invoice

The service works only with abstractions and interfaces, ensuring loose coupling.

---

## 🎯 OOP Concepts Covered

### Encapsulation

Sensitive data is kept private inside classes.

Examples:

- Order
- OrderService

---

### Abstraction

Core services are exposed through interfaces:

- PaymentMethod
- NotificationSender
- DeliveryPartner

---

### Polymorphism

Different implementations can be used interchangeably at runtime.

Example:

```java
PaymentMethod paymentMethod = new CreditCardPayment();

NotificationSender notificationSender =
        new EmailNotification();

DeliveryPartner deliveryPartner =
        new BikeDeliveryPartner();
```

---

### Interfaces

Used to define contracts for:

- Payment Processing
- Notification Delivery
- Product Delivery

---

### Dependency Injection

Dependencies are injected into higher-level modules rather than created internally.

Example:

```java
OrderService service =
        new OrderService(invoiceGenerator);
```

---

### Loose Coupling

The OrderService depends on abstractions rather than concrete implementations.

This allows the system to be extended without modifying existing business logic.

---

### SOLID Principles

The project demonstrates:

- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Dependency Inversion Principle (DIP)

---

## 📂 Repository Structure

```text
Online Shopping Workflow System
│
├── Codechef.java
└── README.md
```

---

## ▶️ Sample Execution

### Order Creation

```java
Order order =
        new Order("ORD101", "Laptop", 50000);
```

### Selected Services

```java
PaymentMethod paymentMethod =
        new CreditCardPayment();

NotificationSender notificationSender =
        new EmailNotification();

DeliveryPartner deliveryPartner =
        new BikeDeliveryPartner();
```

### Output

```text
Credit Card payment processed: 50000.0
EMAIL: Order placed successfully
Bike Delivery assigned for: Laptop

Order ID: ORD101
Product: Laptop
Amount: 50000.0
```

---

## 🚀 Extensibility

The system can easily support additional services without modifying existing code.

### New Payment Method

```java
class DebitCardPayment
        implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println(
            "Debit Card payment processed: "
            + amount
        );
    }
}
```

### New Notification Method

```java
class WhatsAppNotification
        implements NotificationSender {

    @Override
    public void send(String message) {
        System.out.println(
            "WhatsApp: " + message
        );
    }
}
```

### New Delivery Partner

```java
class DroneDeliveryPartner
        implements DeliveryPartner {

    @Override
    public void deliver(String productName) {
        System.out.println(
            "Drone Delivery assigned for: "
            + productName
        );
    }
}
```

---

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Interfaces
- Runtime Polymorphism
- Dependency Injection
- SOLID Principles
- Git
- GitHub

---

## 🌱 Learning Outcomes

This project provides practical experience with:

- Object-Oriented Design
- Service-Oriented Architecture
- Interface-Based Programming
- Runtime Polymorphism
- Dependency Injection
- Loose Coupling
- Clean Code Practices
- SOLID Principles
- Real-World Workflow Modeling

---

## 👨‍💻 Author

**Saurabh Kumar**

- B.Tech Information Technology Student
- Competitive Programmer
- Java & OOP Learner

**GitHub:**  
🔗 https://github.com/saurabh2413001

---

## ⭐ Purpose of This Project

The purpose of this project is to demonstrate how multiple business modules can collaborate through abstraction and interface-based design while maintaining flexibility, scalability, and clean architecture.

The project emphasizes real-world software engineering concepts such as dependency injection, loose coupling, runtime polymorphism, and SOLID principles, making it an excellent practice project for mastering Java OOP design.