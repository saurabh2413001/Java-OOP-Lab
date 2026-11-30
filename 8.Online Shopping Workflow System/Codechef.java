import java.util.*;

// ================= ORDER =================
/*
Responsibilities:
- Store order information
*/
class Order {

    /*
    Create encapsulated fields:
    - orderId
    - productName
    - amount
    */
    private String orderId;
    private String productName;
    private double amount;

    /*
    Initialize order details
    */
    public Order(String orderId, String productName, double amount) {
            this.orderId = orderId;
            this.productName = productName;
            this.amount = amount;
    }

    /*
    Return order ID
    */
    public String getOrderId() {
        return orderId;
    }

    /*
    Return product name
    */
    public String getProductName() {
        return productName;
    }

    /*
    Return order amount
    */
    public double getAmount() {
        return amount;
    }
}


// ================= PAYMENT METHOD =================
/*
Responsibilities:
- Represent generic payment behavior
*/

/*
Complete interface declaration using proper keyword
*/
interface PaymentMethod {

    /*
    Complete method declaration

    - return type should allow no return value
    - method name should be pay
    - parameter datatype should store decimal amount
    - parameter name should be amount
    */
    void pay(double amount);
}


// ================= CREDIT CARD PAYMENT =================
/*
Responsibilities:
- Process credit card payments
*/

/*
TODO:
Complete class declaration:
- use proper keyword for interface implementation
- implement PaymentMethod interface properly
*/
class CreditCardPayment implements PaymentMethod {

    /*
    Complete implementation details:
    - override pay() method properly

    Print exact format:

    Credit Card payment processed: 50000.0
    */
    @Override
    public void pay(double amount) {
        System.out.println("Credit Card payment processed: " + amount);
    }
}


// ================= UPI PAYMENT =================
/*
Responsibilities:
- Process UPI payments
*/

/*
TODO:
Complete class declaration:
- use proper keyword for interface implementation
- implement PaymentMethod interface properly
*/
class UpiPayment implements PaymentMethod {

    /*
    Complete implementation details:
    - override pay() method properly

    Print exact format:

    UPI payment processed: 50000.0
    */
    @Override
    public void pay(double amount) {
        System.out.println("UPI payment processed: " + amount);
    }
}


// ================= NOTIFICATION SENDER =================
/*
Responsibilities:
- Represent generic notification behavior
*/

/*
TODO:
Complete interface declaration using proper keyword
*/
interface NotificationSender {

    /*
    Complete method declaration

    - return type should allow no return value
    - method name should be send
    - parameter datatype should store text data
    - parameter name should be message
    */
    void send(String message);
}


// ================= EMAIL NOTIFICATION =================
/*
Responsibilities:
- Send email notifications
*/

/*

Complete class declaration:
- use proper keyword for interface implementation
- implement NotificationSender interface properly
*/
class EmailNotification implements NotificationSender {

    /*
    Complete implementation details:
    - override send() method properly

    Print exact format:

    EMAIL: Order placed successfully
    */
    @Override
    public void send(String message) {
        System.out.println("EMAIL: " + message);
    }
}


// ================= SMS NOTIFICATION =================
/*
Responsibilities:
- Send SMS notifications
*/

/*
Complete class declaration:
- use proper keyword for interface implementation
- implement NotificationSender interface properly
*/
class SMSNotification implements NotificationSender {

    /*
    Complete implementation details:
    - override send() method properly

    Print exact format:

    SMS: Order placed successfully
    */
    @Override
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}


// ================= DELIVERY PARTNER =================
/*
Responsibilities:
- Represent generic delivery behavior
*/

/*
Complete interface declaration using proper keyword
*/
interface DeliveryPartner {

    /*
    Complete method declaration

    - return type should allow no return value
    - method name should be deliver
    - parameter datatype should store text data
    - parameter name should be productName
    */
    void deliver(String productName);
}


// ================= BIKE DELIVERY PARTNER =================
/*
Responsibilities:
- Handle bike deliveries
*/

/*
Complete class declaration:
- use proper keyword for interface implementation
- implement DeliveryPartner interface properly
*/
class BikeDeliveryPartner implements DeliveryPartner {

    /*
    Complete implementation details:
    - override deliver() method properly

    Print exact format:

    Bike Delivery assigned for: Laptop
    */
    @Override
    public void deliver(String productName) {
        System.out.println("Bike Delivery assigned for: " + productName);
    }
}


// ================= INVOICE GENERATOR =================
/*
Responsibilities:
- Generate invoice summary
*/
class InvoiceGenerator {

    /*
    Generate formatted invoice

    Exact format:

    Order ID: ORD101
    Product: Laptop
    Amount: 50000.0
    */
    public String generateInvoice(Order order) {
        String invoice = "Order ID: " + order.getOrderId() + "\n" +
                         "Product: " + order.getProductName() + "\n" +
                         "Amount: " + order.getAmount() + "\n";
                         return invoice;
    }
}


// ================= ORDER SERVICE =================
/*
Responsibilities:
- Coordinate shopping workflow
- Delegate payment processing
- Delegate notification sending
- Delegate delivery assignment
*/
class OrderService {

    /*
    Create encapsulated dependency:
    - InvoiceGenerator invoiceGenerator
    */
   private InvoiceGenerator invoiceGenerator;

    /*
    Initialize InvoiceGenerator dependency
    */
    public OrderService(InvoiceGenerator invoiceGenerator) {
            this.invoiceGenerator = invoiceGenerator;
    }

    /*
    Execute complete order workflow

    Flow:
    1. process payment
    2. send notification
    3. assign delivery
    4. generate invoice
    5. print invoice

    Important:
    - avoid implementation-specific conditions
    - use abstraction and polymorphism
    */
    public void processOrder(Order order,
                             PaymentMethod paymentMethod,
                             NotificationSender notificationSender,
                             DeliveryPartner deliveryPartner) {
                            
                            paymentMethod.pay(order.getAmount());
                            notificationSender.send("Order placed successfully");
                            deliveryPartner.deliver(order.getProductName());
                            System.out.println("");
                            System.out.println(invoiceGenerator.generateInvoice(order));

    }
}


// ================= MAIN =================
public class Codechef {

    public static void main(String[] args) {

        Order order = new Order("ORD101", "Laptop", 50000);

        PaymentMethod paymentMethod = new CreditCardPayment();

        NotificationSender notificationSender = new EmailNotification();

        DeliveryPartner deliveryPartner = new BikeDeliveryPartner();

        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        OrderService service = new OrderService(invoiceGenerator);

        service.processOrder(order, paymentMethod, notificationSender, deliveryPartner);
    }
}