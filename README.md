# DCIT 201 Assignment 1

**Name:** Maron Kabukuor Amenyah  
**Student ID:** 22487509  
**Repository:** https://github.com/Maron-kabs/dcit201-assignment1-java-22487509

## How to run

You need Java 16 or newer. Go into a question's folder, compile, then run its test:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

| Folder | Run |
|---|---|
| q1-encapsulation | `java WalletTest` |
| q2-inheritance | `java VehicleTest` |
| q3-polymorphism | `java PayrollTest` |
| q4-abstraction | `java NotificationTest` |

## Question 1: Encapsulation

```
Valid deposit of 10000: true
Invalid deposit of -50: false
Withdraw 200, wrong PIN: false
Withdraw 200, correct PIN: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Kofi withdraws 1000 (over balance): false
Ama withdraws 4600 (over daily limit): false
Change PIN, wrong old PIN: false
Change PIN, correct old PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 9500.00
Ama's transactions: 3
Kofi Boateng (055****567): GHS 300.00
Kofi's transactions: 1
```

There is no `setBalance()` because money should only move through deposit, withdraw or transfer, where the rules are checked. There is no `getPin()` because a PIN is secret, and the wallet can check it without showing it to anyone.

If `balance` were public, anyone could write `ama.balance = 1000000;` and get free money, with no PIN and no record of it.

## Question 2: Inheritance

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4321-22 | Capacity: 50 | Company: Intercity Express
Fare for 20 km: GHS 50.00
Reg: GW-8765-25 | Capacity: 30 | Company: VIP Travels | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

Class hierarchy:

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Error when `Taxi` overrides `getRegistrationNumber()`:

```
Taxi.java:14: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is `final` in `Vehicle`, so no subclass can change it. That way, a taxi can't give a false registration number.

## Question 3: Polymorphism

```
S001 | Ama Mensah | Salaried | GHS 4000.00
H001 | Kofi Boateng | Hourly | GHS 3500.00
C001 | Esi Owusu | Commission | GHS 2500.00
I001 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Bonus for Ama Mensah (10%): GHS 400.00
Bonus for Ama Mensah (15%): GHS 600.00
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 10000.00
Yaw Asante is on a fixed amount


**Compile-time:** the two `calculateBonus` methods. Java picks one from the arguments before the program runs.

**Run-time:** `calculatePay()` and `getRole()`. Java picks the version while the program is running.

The array type is `Employee[]`, but each object in it is still an hourly worker, an intern and so on. Java looks at the actual object, so each one prints its own role.

## Question 4: Abstraction


SMS to 0241234567: Lab starts at 9am (GHS 0.05)
SMS to 0551234567: Dear student, Dear student, De... (GHS 0.10)
FAILED: invalid SMS recipient 12345
Email to ama@st.ug.edu.gh: Your assignment has been recei... (GHS 0.00)
Push to tok_abc12345: Results are out (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0551234567 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

Error for `new Notification(...)`:

```
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is unfinished on its own  it doesn't say which channel it uses or what it costs. Java only lets us create the complete types, such as `SmsNotification`.

It is an abstract class because every notification shares a recipient, a message and `send()`. `Schedulable` is an interface because it is just an extra ability: SMS and email have it, but push does not.

## AI use
i used claude AI to check the errors i got in the code before commiting and pusshing

## Question 3: Polymorphism

```
S001 | Ama Mensah | Salaried | GHS 4000.00
H001 | Kofi Boateng | Hourly | GHS 3500.00
C001 | Esi Owusu | Commission | GHS 2500.00
I001 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Bonus for Ama Mensah (10%): GHS 400.00
Bonus for Ama Mensah (15%): GHS 600.00
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 10000.00
Yaw Asante is on a fixed amount
```

**Compile-time:** the two `calculateBonus` methods. They have the same name, but one also takes a percent. Java picks one from the arguments before the program runs.

**Run-time:** `calculatePay()` and `getRole()`. Each subclass can have its own version, and Java picks the right one while the program is running.

The array type is `Employee[]`, but each object in it is still an hourly worker, an intern and so on. Java looks at the actual object, so each one prints its own role.
## AI use

I used Claude to write most of the code and tests, helped me fix problems in VS Code, and ran the programs to get the outputs and errors above I wrote the README answers myself, and Claude checked them.

## Question 4: Abstraction

```
SMS to 0241234567: Lab starts at 9am (GHS 0.05)
SMS to 0551234567: Dear student, Dear student, De... (GHS 0.10)
FAILED: invalid SMS recipient 12345
Email to ama@st.ug.edu.gh: Your assignment has been recei... (GHS 0.00)
Push to tok_abc12345: Results are out (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0551234567 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

Error for `new Notification(...)`:

```
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is unfinished on its own: it doesn't say which channel it uses or what it costs. Java only lets us create the complete types, such as `SmsNotification`.

It is an abstract class because every notification shares a recipient, a message and `send()`. `Schedulable` is an interface because it is just an extra ability: SMS and email have it, but push does not.

## AI use

I used claude to heelp me draft these answers, and ran the programs to get the outputs and errors above.