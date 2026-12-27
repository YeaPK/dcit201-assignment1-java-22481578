# DCIT 201 Assignment 1: Object-Oriented Programming in Java

- **Name:** Papa Kow Ashun-Staffiere
- **Student ID:** 22481578
- **Repository:** https://github.com/YeaPK/dcit201-assignment1-java-22481578

## How to run

Java 17 or later is needed. Open a terminal in the question's folder, then:

| Question | Folder | Commands |
|---|---|---|
| 1 | `q1-encapsulation` | `javac *.java` then `java WalletTest` |
| 2 | `q2-inheritance` | `javac *.java` then `java VehicleTest` |
| 3 | `q3-polymorphism` | `javac *.java` then `java PayrollTest` |
| 4 | `q4-abstraction` | `javac *.java` then `java NotificationTest` |

## Question 1: Encapsulation

### Output

```
--- Deposits ---
Ama deposits 8000 (expect true): true
Ama deposits -50 (expect false): false

--- Withdrawals ---
Wrong PIN (expect false): false
Amount of 0 (expect false): false
Ama withdraws 500 (expect true): true

--- Transfers ---
Ama sends Kofi 1000 (expect true): true
Ama sends to herself (expect false): false
Ama sends to null (expect false): false

--- More than the balance ---
Kofi withdraws 2000 (expect false): false

--- Daily limit ---
Ama withdraws 4000 (expect false): false

--- PIN change ---
Wrong old PIN (expect false): false
New PIN too short (expect false): false
Correct change (expect true): true
Withdraw with old PIN (expect false): false
Withdraw with new PIN (expect true): true

--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits

--- Final wallets ---
Ama Mensah (024****567): GHS 6400.00 | Transactions: 4
Kofi Boateng (020****543): GHS 1000.00 | Transactions: 1
```

### Why there is no setBalance() and no getPin()

A `setBalance()` method would let any code change the balance to any amount without a deposit or withdrawal. The PIN check, the balance check and the daily limit would all be skipped. The balance should only change through `deposit()`, `withdraw()` and `transfer()`, because those methods check the rules.

A `getPin()` method would let any code read the PIN and then use it to withdraw money. No other class needs to see the PIN. The wallet compares the PIN it is given with its own and only answers true or false.

### What could go wrong if balance were public

Any class could write `wallet.balance = 1000000;` or make the balance negative. No rule would be checked, `transactionCount` would not go up, and it would be hard to find which code made the change.

## Question 2: Inheritance

### Output

```
Vehicle -> Reg: GR-1234-24 | Capacity: 15
   Fare for 20 km: GHS 35.00
Trotro -> Reg: GT-2345-23 | Capacity: 15 | Route: Madina - Circle
   Fare for 20 km: GHS 19.00
Taxi -> Reg: GE-3456-25 | Capacity: 4 | A/C: Yes
   Fare for 20 km: GHS 48.00
Taxi -> Reg: GW-4567-22 | Capacity: 4 | A/C: No
   Fare for 20 km: GHS 40.00
IntercityBus -> Reg: AS-5678-24 | Capacity: 50 | Company: Star Coaches
   Fare for 20 km: GHS 70.00
VipBus -> Reg: GR-6789-25 | Capacity: 30 | Company: Royal Coaches | Wi-Fi: Yes
   Fare for 20 km: GHS 105.00
```

### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Trying to override getRegistrationNumber() in Taxi

```
Taxi.java:31: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, and a final method cannot be overridden. The compiler therefore rejects the version in `Taxi`. This guarantees that every type of vehicle returns its real registration number. I removed the method again so that the code compiles.

## Question 3: Polymorphism

### Output

```
--- Staff ---
S001 | Abena Osei | Salaried | GHS 4500.00
H001 | Kwame Asante | Hourly | GHS 3500.00
C001 | Efua Darko | Commission | GHS 3500.00
I001 | Yaw Owusu | Intern | GHS 1200.00

--- Total payroll ---
GHS 12700.00

--- Bonus for Abena Osei ---
Default 10%: GHS 450.00
Custom 15%: GHS 675.00

--- Descriptions ---
Abena Osei is on a fixed amount
Kwame Asante worked 170.0 hours
Efua Darko sold goods worth GHS 30000.00
Yaw Owusu is on a fixed amount
```

### Compile-time polymorphism

The two `calculateBonus` methods in `Payroll` are overloaded: they have the same name but different parameters. The compiler chooses between them by looking at the arguments in the call.

### Run-time polymorphism

`calculatePay()` and `getRole()` are overridden in the subclasses. When `totalPayroll()` calls `e.calculatePay()`, Java chooses the version to run from the actual object while the program is running. The same thing happens when `toString()` calls `getRole()` and `calculatePay()`.

### Why each employee prints the correct role

`Employee[]` is only the type of the references in the array. The objects themselves are still an `HourlyEmployee`, a `CommissionEmployee`, an `Intern` and so on. For an overridden method, Java uses the type of the object and not the type of the reference, so `getRole()` on an `Intern` object returns "Intern".

## Question 4: Abstraction

### Output

```
--- Sending ---
SMS to 0241234567: Lab moved to 2pm (GHS 0.05)
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to ama@st.ug.edu.gh: Your assignment has been recei... (GHS 0.00)
FAILED: invalid Email recipient: ama.ug.edu.gh
Push to tok_abc12345: Results are out (GHS 0.00)
FAILED: invalid Push recipient: tok_abc
Total cost: GHS 0.15

--- Scheduling ---
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

### Trying new Notification(...) in main

```
NotificationTest.java:12: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract. It has no body for `getChannel()`, `isValidRecipient()` and `getCost()`, so an object made directly from it would be incomplete. Only its concrete subclasses can be created. I removed the line again so that the code compiles.

### Why Notification is an abstract class and Schedulable is an interface

All notifications share the same data (recipient and message) and the same `send()` code. An abstract class can hold those fields, a constructor and finished methods, and still leave the channel-specific methods to the subclasses.

`Schedulable` only describes something that a class can do. It has no data or shared code, and not every notification has this ability: SMS and email can be scheduled, but push cannot. A class can extend only one class but can implement interfaces as well, so `SmsNotification` can be a `Notification` and also be `Schedulable`.

## AI tool statement

I used AI tools to explain concepts and how to implement them, as well as to test the programs I wrote.
