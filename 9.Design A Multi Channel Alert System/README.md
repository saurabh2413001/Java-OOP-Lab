# Multi-Channel Alert System

## Overview

The Multi-Channel Alert System is a Java-based application that demonstrates the implementation of Object-Oriented Programming (OOP) concepts such as Interfaces, Abstraction, Encapsulation, Polymorphism, and Dependency Injection.

The system allows alerts to be delivered through multiple communication channels including Email, SMS, and Push Notifications while maintaining a complete delivery history.

---

## Features

- Send alerts through multiple communication channels
- Common notification interface for all alert types
- Notification history management
- Encapsulation of alert records
- Polymorphic alert delivery
- Easy to extend with new notification channels

---

## Technologies Used

- Java
- OOP Concepts
- ArrayList Collection Framework

---

## Project Structure

NotificationSender (Interface)
│
├── EmailNotification
├── SMSNotification
└── PushNotification
│
├── NotificationService
└── NotificationHistory

---

## Components

### NotificationSender Interface

Defines a common contract for all notification channels.

```java
interface NotificationSender {
    void send(String recipient, String message);
}
```

### EmailNotification

Handles email alert delivery.

Example Output:

```
EMAIL sent to codechef@gmail.com: Order Placed
```

### SMSNotification

Handles SMS alert delivery.

Example Output:

```
SMS sent to 9876543210: OTP Generated
```

### PushNotification

Handles push notification delivery.

Example Output:

```
PUSH sent to DEVICE_101: Payment Successful
```

### NotificationHistory

Stores alert delivery records and displays notification history.

Sample History Record:

```
EMAIL -> codechef@gmail.com
```

### NotificationService

Coordinates the complete alert workflow:

1. Sends the alert
2. Creates a history record
3. Saves the record in notification history

This is achieved using abstraction and polymorphism without channel-specific conditions.

---

## OOP Concepts Demonstrated

### Interface

Provides a common contract for all notification channels.

### Abstraction

The service interacts with the NotificationSender interface rather than concrete classes.

### Encapsulation

Internal data is protected using private access modifiers.

```java
private List<String> records;
private NotificationHistory history;
```

### Polymorphism

Different notification channels are treated uniformly through the same interface.

```java
NotificationSender email = new EmailNotification();
NotificationSender sms = new SMSNotification();
NotificationSender push = new PushNotification();
```

### Dependency Injection

Dependencies are supplied through constructors.

```java
NotificationService service =
    new NotificationService(history);
```

---

## Sample Output

```
EMAIL sent to codechef@gmail.com: Order Placed
SMS sent to 9876543210: OTP Generated
PUSH sent to DEVICE_101: Payment Successful

=== Notification History ===
EMAIL -> codechef@gmail.com
SMS -> 9876543210
PUSH -> DEVICE_101
```

---

## Future Enhancements

- WhatsApp Alerts
- Telegram Notifications
- Slack Notifications
- Alert Priority Levels
- Scheduled Notifications
- Database Integration
- User Authentication

---

## Conclusion

The Multi-Channel Alert System demonstrates a clean and scalable OOP-based design for sending alerts through different communication channels. The use of interfaces and polymorphism makes the system flexible, reusable, maintainable, and easy to extend with additional notification types in the future.
