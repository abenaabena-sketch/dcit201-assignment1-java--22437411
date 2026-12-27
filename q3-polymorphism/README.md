# DCIT 201 – Java Assignment 1

**Name:** Esther Donkor  
**Student ID:** 23437411  
**Course:** DCIT 201  
**Language:** Java

## GitHub Repository

Repository link: [Add your GitHub repository link here]

## Project Description

This assignment demonstrates the four main principles of Object-Oriented Programming (OOP) in Java:

1. Encapsulation – Mobile Money Wallet
2. Inheritance – Vehicle Fare System
3. Polymorphism – Employee Payroll System
4. Abstraction – Notification System

## Project Structure

```text
dcit201-assignment1-java-23437411/
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
├── q4-abstraction/
├── .gitignore
└── README.md
```

## How to Compile and Run

Open the terminal inside the project folder and run each question independently.

### Question 1 – Encapsulation

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 – Inheritance

Return to the main project folder before running:

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 – Polymorphism

Return to the main project folder before running:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4 – Abstraction

Return to the main project folder before running:

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

# Test Outputs

## Question 1 – WalletTest Output

```text
MOBILE MONEY WALLET TEST
------------------------
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Large withdrawal: false
Daily limit test: false
PIN change: true
Invalid phone number caught: Invalid phone number

FINAL WALLET DETAILS
Esther Donkor (024****567): GHS 8500.00
Ama Mensah (055****543): GHS 500.00

Wallet 1 transactions: 3
Wallet 2 transactions: 1
```

The test demonstrated encapsulation, input validation, PIN protection, transaction counting and the daily withdrawal limit.

## Question 2 – VehicleTest Output

```text
TRANSPORT FARE TEST
-------------------

Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 40.00

Reg: GR-5678-24 | Capacity: 18 | Route: Accra - Madina
Fare for 20 km: GHS 24.00

Reg: GR-9012-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GR-3456-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GR-7890-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 82.50
```

The test demonstrated inheritance, constructor chaining, method overriding and runtime method dispatch.

## Question 3 – PayrollTest Output

```text
EMPLOYEE PAYROLL
----------------

Staff ID: EMP001 | Name: Esther Donkor | Role: Salaried | Pay: GHS 5000.00
Esther Donkor is a salaried employee.

Staff ID: EMP002 | Name: Ama Mensah | Role: Hourly | Pay: GHS 5700.00
Ama Mensah worked 180.0 hours.

Staff ID: EMP003 | Name: John Mensah | Role: Commission | Pay: GHS 2500.00
John Mensah made sales of GHS 10000.00

Staff ID: EMP004 | Name: Kwame Asare | Role: Intern | Pay: GHS 1200.00
Kwame Asare receives a fixed GHS 1200.00.

Total Payroll: GHS 14400.00
10% Bonus for Esther: GHS 500.00
15% Bonus for Esther: GHS 750.00
```

The test demonstrated runtime polymorphism through method overriding and compile-time polymorphism through method overloading.

## Question 4 – NotificationTest Output

```text
NOTIFICATION TEST
-----------------

Sent via SMS to 0241234567: Your payment has been received... | Cost: GHS 0.05
Sent via Email to esther@example.com: Welcome to our notification se... | Cost: GHS 0.00
Sent via Push Notification to tok_123456789: You have a new notification. | Cost: GHS 0.00
Failed: Invalid recipient - 12345
Sent via SMS to 0559876543: This is a very long SMS messag... | Cost: GHS 0.10

Total notification cost: GHS 0.15

SCHEDULED NOTIFICATIONS
-----------------------
SMS scheduled for 2026-12-25 10:00
Email scheduled for 2026-12-25 10:00
SMS scheduled for 2026-12-25 10:00
```

The test demonstrated abstraction using an abstract class and an interface. Invalid recipients were rejected, and only valid schedulable notifications were scheduled.

# Answers to Conceptual Questions

## Question 1 – Encapsulation

Encapsulation is the process of protecting an object's internal data by restricting direct access to its fields and providing controlled access through public methods.

In the MoMoWallet class, sensitive information such as the PIN and balance is private. Deposits, withdrawals, transfers and PIN changes are performed through methods that enforce validation rules.

For example, there is no public setBalance() method or getPin() method. This prevents external classes from directly modifying the balance or retrieving the PIN.

## Question 2 – Inheritance

Inheritance allows a subclass to reuse and extend the functionality of a parent class.

### Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Vehicle contains common properties and methods shared by the different vehicle types.

Trotro overrides the fare calculation to use its own rate.

Taxi adds an air-conditioning surcharge.

IntercityBus inherits the standard fare calculation and adds company information.

VipBus extends IntercityBus and applies an additional fare multiplier.

### Why can getRegistrationNumber() not be overridden?

The getRegistrationNumber() method is declared final in Vehicle. A final method can be inherited and called by subclasses, but it cannot be overridden.

Temporary compiler-error experiment:

```text
[Paste the exact compiler error here after running the experiment]
```

This restriction ensures that every vehicle uses the same implementation for retrieving its registration number.

## Question 3 – Polymorphism

Polymorphism allows objects of different classes to be treated through a common parent type while behaving according to their actual class.

### Compile-time polymorphism

Compile-time polymorphism occurs through method overloading. The compiler determines which method to call based on the number and types of arguments.

Example:

```java
calculateBonus(Employee employee)
calculateBonus(Employee employee, double percent)
```

Both methods have the same name but different parameter lists.

### Runtime polymorphism

Runtime polymorphism occurs through method overriding. The method implementation is selected at runtime based on the actual object type.

For example, calculatePay() behaves differently for an HourlyEmployee and a CommissionEmployee.

### Why is polymorphism useful with Employee[]?

An Employee array can store different employee subclasses:

```java
Employee[] employees = {
    new Employee(...),
    new HourlyEmployee(...),
    new CommissionEmployee(...),
    new Intern(...)
};
```

The program can process all employees using the same loop while each object provides its own pay calculation and role.

Calling getRole() instead of directly displaying a fixed role allows each subclass to return its correct employee type.

## Question 4 – Abstraction

Abstraction hides implementation details and exposes essential operations.

The Notification abstract class defines common notification properties and operations, while its subclasses provide their own implementations for recipient validation, channel identification and cost calculation.

### Abstract class versus interface

An abstract class can contain:

- Instance variables
- Constructors
- Abstract methods
- Concrete methods

An interface defines a contract that implementing classes must follow.

In this assignment, Notification is an abstract class because all notifications share recipient and message properties.

Schedulable is an interface because scheduling is an additional capability that only certain notifications support.

SmsNotification and EmailNotification implement Schedulable, while PushNotification does not.

### Why can an abstract class not be instantiated?

An abstract class is incomplete by design and may contain methods without implementations. It must be extended by a concrete subclass before objects can be created.

Temporary compiler-error experiment:

```text
[Paste the exact compiler error here after running the experiment]
```

## AI Usage Declaration

I used ChatGPT to cross-check my code against the assignment instructions, identify possible errors, and verify my test outputs. I also used it to clarify Java Object-Oriented Programming concepts and understand compiler errors. I tested the programs locally and reviewed the results myself.