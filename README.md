# DCIT 201 Assignment 1 - Java

**Full name:** ROBERT MENSAH  
**Student ID:** 22454304  
**GitHub repository:** https://github.com/ROBERT-MENSAH/dcit201-assignment1-java-22454304

## How to run

Run the commands from the corresponding question folder.

### Q1 - Encapsulation

```powershell
javac *.java
java WalletTest
```

### Q2 - Inheritance

```powershell
javac *.java
java VehicleTest
```

### Q3 - Polymorphism

```powershell
javac *.java
java PayrollTest
```

### Q4 - Abstraction

```powershell
javac *.java
java NotificationTest
```

## Q1 output

```text
Valid deposit: true
Invalid deposit: false
Wrong-PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Transfer to null: false
Transfer to same wallet: false
Withdrawal over balance: false
Withdrawal breaking daily limit: false
PIN change: true
Wrong old PIN: false
Invalid new PIN: false
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama Mensah (024****4567): GHS 6700.00
Kojo Mensah (020****6543): GHS 500.00
```

The class has no `setBalance()` because direct external balance changes would bypass deposit, withdrawal, transfer and daily-limit rules. It has no `getPin()` because exposing or returning the PIN lets outside code read it and make unauthorized checks or changes. If `balance` were public, any code could add to or subtract from it, create invalid balances, bypass transaction limits, and make it difficult for the wallet to keep a reliable audit count.

## Q2 output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
20 km fare: GHS 21.00
Reg: TX-1001-24 | Capacity: 4 | A/C: Yes
20 km fare: GHS 50.40
Reg: IC-2002-24 | Capacity: 45 | Company: STC
20 km fare: GHS 60.00
Reg: VIP-3003-24 | Capacity: 35 | Company: Metro Mass | Wi-Fi: Yes
20 km fare: GHS 105.00
```

Hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
├── IntercityBus
│   └── VipBus
```

Attempting to override `getRegistrationNumber()` in `Taxi` produced:

```text
TaxiOverrideAttempt.java:9: error: getRegistrationNumber() in TaxiOverrideAttempt cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
overridden method is final
1 error
```

The method is declared `public final` in `Vehicle`, so Java prohibits subclasses from changing its behavior.

## Q3 output

```text
EMP001 | Ama Mensah | Salaried | GHS 5000.00
EMP002 | Kwame Osei | Hourly | GHS 4375.00
EMP003 | Yaa Boateng | Commission | GHS 5000.00
EMP004 | Esi Addo | Intern | GHS 1200.00
Total payroll: GHS 15575.00
10% bonus for Kwame: GHS 437.50
15% bonus for Kwame: GHS 656.25
Ama Mensah is on a fixed amount.
Kwame Osei worked 170.0 hours.
Yaa Boateng sold GHS 40000.00.
Esi Addo is on a fixed amount.
```

Compile-time polymorphism appears in overloaded `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)`: the compiler chooses the overload from the arguments. It also appears in the common `Employee` method calls made from an `Employee[]` array.

Run-time polymorphism appears when `calculatePay()`, `getRole()` and `toString()` execute: Java dispatches the call to the actual object such as `HourlyEmployee`, `CommissionEmployee` or `Intern` at run time. Although every array element is referenced as `Employee`, dynamic dispatch lets `getRole()` and `calculatePay()` use each subclass implementation, so every object prints its correct role and pay.

## Q4 output

```text
SMS -> 0241234567: Class at 10 am | Cost: GHS 0.05
EMAIL -> student@ug.edu.gh: Assignment deadline | Cost: GHS 0.00
PUSH -> tok_device123: New notice | Cost: GHS 0.00
FAILURE: Invalid SMS recipient: 123
SMS -> 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10
Total cost: GHS 0.15
SMS scheduled for 2026-12-20 09:00 to 0241234567
EMAIL scheduled for 2026-12-20 09:00 to student@ug.edu.gh
SMS scheduled for 2026-12-20 09:00 to 0209876543
```

Attempting `new Notification(...)` produced:

```text
NotificationAttempt.java:5: error: Notification is abstract; cannot be instantiated
        Notification notification = new Notification("0241234567", "Test");
                                    ^
1 error
```

`Notification` is abstract because it describes a general notification while channel-specific recipient validation, channel names and costs must be implemented by subclasses. `Schedulable` is an interface because scheduling is a capability that only SMS and email implement; it declares behavior without defining notification state or shared implementation.

## AI statement

I used GitHub Copilot in VS Code to help explain Java features, review compiler errors and edit this assignment. I reviewed the files and ran all four test programs.
