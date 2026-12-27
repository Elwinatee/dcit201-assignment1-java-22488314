# dcit201-assignment1-java-22488314
# DCIT 201: Programming I — Assignment 1 (Object-Oriented Programming in Java)

* **Name:** Elwina Gmah
* **Student ID:** 22488314
* **Course:** DCIT 201 — Programming I (Java)

---

## How to Compile and Run

Open a terminal inside each question folder and run:

### Question 1: Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Written Answers

### Question 1 — Encapsulation
1. **Why `setBalance()` and `getPin()` are omitted:**  
   Omitting `setBalance()` ensures the balance can only be modified through controlled methods (`deposit`, `withdraw`, and `transfer`) that enforce business rules such as positive amounts, sufficient funds, and the daily limit of GHS 5,000. Omitting `getPin()` protects sensitive user security credentials from being read or exposed outside the class.
2. **What would go wrong if `balance` were `public`:**  
   Any external code could directly assign invalid values like `wallet.balance = 1000000` or `wallet.balance = -500`, completely bypassing PIN authentication, transaction counting, and daily withdrawal limits.

---

### Question 2 — Inheritance
1. **Class Hierarchy Diagram:**
   ```text
   Vehicle
   ├── Trotro
   ├── Taxi
   └── IntercityBus
       └── VipBus
   ```
2. **Effect of trying to override `getRegistrationNumber()` in `Taxi`:**  
   The Java compiler throws a compile-time error:  
   `error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle; overridden method is final`  
   Marking a method as `final` prevents subclasses from altering core identity behavior.

---

### Question 3 — Polymorphism
1. **Compile-time polymorphism (Method Overloading):**  
   In `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` share the same method name with different parameter lists. The compiler resolves which method to call at compile time based on the arguments passed.
2. **Run-time polymorphism (Method Overriding):**  
   `Employee`, `HourlyEmployee`, `CommissionEmployee`, and `Intern` all override `calculatePay()` and `getRole()`. Even though the array in `PayrollTest` is declared as `Employee[]`, Java uses dynamic method dispatch at runtime to execute the overridden method belonging to each object's actual subclass.

---

### Question 4 — Abstraction
1. **Attempting `new Notification("0241234567", "Hello")`:**  
   The compiler produces an error:  
   `error: Notification is abstract; cannot be instantiated`  
   Abstract classes are incomplete blueprints containing abstract methods without implementations, so objects cannot be created directly from them.
2. **Why `Notification` is an abstract class while `Schedulable` is an interface:**  
   `Notification` is an abstract class because all notification channels share common state (`recipient` and `message`) and shared concrete behavior (`send()`). `Schedulable` is an interface because scheduling is an optional capability implemented only by channels that support delayed delivery (`SmsNotification` and `EmailNotification`), while `PushNotification` does not need it.
