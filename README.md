\# DCIT 201 – Programming I: Assignment 1



\## Student Information



\- \*\*GitHub Repository:\*\* \[dcit201-assignment1-java-22481847](https://github.com/DevVortex-can/dcit201-assignment1-java-22481847)

\- \*\*Student Name:\*\* Frank Atsu Zuh

\- \*\*Student ID:\*\* 22481847

\- \*\*Course:\*\* DCIT 201 – Programming I

\- \*\*Academic Year:\*\* 2026/2027



\## 1. Project Overview



This project demonstrates the four fundamental principles of Object-Oriented Programming (OOP) using Java:



1\. Encapsulation

2\. Inheritance

3\. Polymorphism

4\. Abstraction



Each question is implemented in a separate folder to ensure proper organisation and separation of the different concepts.



\## 2. Project Structure



```text

DCIT201-ASSIGNMENT1-22481847/

│

├── q1-encapsulation/

│

├── q2-inheritance/

│

├── q3-polymorphism/

│

├── q4-abstraction/

│

├── .gitignore

└── README.md

```



\## 3. Question 1 – Encapsulation



\*\*Project: Mobile Money Wallet\*\*



Encapsulation is the OOP principle of restricting direct access to an object's internal data and providing controlled methods for interacting with it.



In this question, a Mobile Money Wallet system was implemented.



The wallet protects sensitive information such as the PIN and balance using private fields.



The system supports:

\- Depositing money.

\- Withdrawing money.

\- Transferring money between wallets.

\- Changing the wallet PIN.

\- Checking transaction counts.

\- Validating phone numbers.

\- Enforcing daily withdrawal limits.

\- Masking phone numbers when displaying wallet information.



The PIN is not exposed through a getter, and the balance is modified through controlled wallet operations rather than a public setter.



\### Sample Program Output



```text

===== MOBILE MONEY WALLET TEST =====



1\. Valid deposit: true

2\. Invalid deposit: false

3\. Wrong PIN withdrawal: false

4\. Successful withdrawal: true

5\. Successful transfer: true

6\. Withdrawal exceeding balance: false

7\. Withdrawal exceeding daily limit: false

8\. PIN change: true

New PIN verification: true

9\. Invalid phone caught: Invalid phone number



===== FINAL WALLET DETAILS =====

Frank (024\*\*\*\*567): GHS 6500.00

Ama (055\*\*\*\*543): GHS 2000.00



Wallet 1 transactions: 4

Wallet 2 transactions: 1

```

\### Explanation of Encapsulation



The class does not provide a setBalance() method because the balance

must only be changed through controlled operations such as deposit(),

withdraw() and transfer(). These methods enforce the wallet's rules

and prevent unauthorised changes to the balance.



The class also does not provide a getPin() method because the PIN is

sensitive information and should not be accessible from outside the

class. Exposing it could compromise the security of the wallet.



If balance were public, other classes could change it directly without

following the wallet's rules. For example, someone could assign a

negative balance or increase the balance without making a deposit.

This would violate data integrity.



\## 4. Question 2 – Inheritance



\*\*Project: Transport Fare System\*\*



Inheritance allows a class to acquire fields and methods from another class.



In this question, a parent class called `Vehicle` was implemented. Different vehicle types inherit from this class and provide their own specialised behaviour.



The transport system includes:

\- Taxi

\- Trotro

\- IntercityBus

\- VipBus





The subclasses reuse common vehicle properties and override suitable methods such as `calculateFare()` and `getDetails()`.



The `getRegistrationNumber()` method in the `Vehicle` class is declared `final`.



\### Demonstration of the final Method



A temporary attempt was made to override `getRegistrationNumber()` inside the `Taxi` subclass.



The Java compiler rejected the attempt with the following error:



```text

error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle

overridden method is final

```



This demonstrates that a method declared `final` cannot be overridden by a subclass.

\### Vehicle Class Hierarchy



Vehicle

├── Trotro

├── Taxi

└── IntercityBus

&#x20;   └── VipBus



The Vehicle class is the parent class of Trotro, Taxi and

IntercityBus. VipBus extends IntercityBus and inherits its

properties and methods.



The temporary method was subsequently removed, and the original program compiled and executed successfully.



\### Sample Program Output



```text

===== TRANSPORT FARE SYSTEM =====



Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra

Fare for 20 km: GHS 21.00



Reg: GR-5678-25 | Capacity: 4 | A/C: Yes

Fare for 20 km: GHS 60.00



Reg: AS-1234-24 | Capacity: 50 | Company: STC

Fare for 20 km: GHS 60.00



Reg: GT-9876-26 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes

Fare for 20 km: GHS 120.00

```



\## 5. Question 3 – Polymorphism



\*\*Project: Staff Payroll System\*\*



Polymorphism allows objects of different classes to be treated through a common parent type while maintaining their individual behaviours.



The payroll system implements different employee types, including:



\- Salaried Employee

\- Hourly Employee

\- Commission Employee

\- Intern



The system demonstrates:



\*\*Compile-time polymorphism:\*\* Method overloading is demonstrated through different versions of `calculateBonus()`.



\*\*Runtime polymorphism:\*\* Method overriding is demonstrated through specialised implementations of methods such as `calculatePay()` and `getRole()`.



An `Employee` array is used to hold different employee subclasses. Java's dynamic method dispatch ensures that the appropriate subclass implementation is executed.



\### Sample Program Output



```text

===== STAFF PAYROLL SYSTEM =====

ID: EMP001 | Name: Kwame | Role: Salaried | Pay: GHS 5000.00

ID: EMP002 | Name: Ama | Role: Hourly | Pay: GHS 4750.00

ID: EMP003 | Name: John | Role: Commission | Pay: GHS 2500.00

ID: EMP004 | Name: Akosua | Role: Intern | Pay: GHS 1200.00



Total Payroll: GHS 13450.00

Default Bonus (10%): GHS 500.00

Custom Bonus (15%): GHS 750.00



===== EMPLOYEE DESCRIPTIONS =====

Kwame is on a fixed amount.

Ama worked 180.0 hours.

John made sales of GHS 10000.00

Akosua is on a fixed amount.

```

\### Explanation of Polymorphism



Compile-time polymorphism is demonstrated through method

overloading in the calculateBonus() method. The Payroll class

contains two versions of this method: one accepts an Employee

object, while the other accepts an Employee object and a percentage.



Runtime polymorphism is demonstrated through method overriding.

The subclasses provide their own implementations of methods such

as calculatePay() and getRole().



Although the employees are stored in an Employee\[] array, each

object retains its actual subclass type. Java's dynamic method

dispatch calls the appropriate overridden method at runtime.

This allows each employee to display the correct role and calculate

pay according to their specific implementation.



\## 6. Question 4 – Abstraction



\*\*Project: Student Notification Service\*\*



Abstraction involves hiding implementation details and exposing only the essential features of an object.



An abstract class called `Notification` was implemented to provide common properties and methods for different notification types.



The system supports:

\- SMS notifications.

\- Email notifications.

\- Push notifications.



The `Notification` abstract class defines common information such as the recipient and message. It also declares abstract methods that subclasses must implement.



An interface called `Schedulable` is used to represent the ability to schedule notifications.



\### Demonstration of Abstract Class Instantiation



A temporary attempt was made to instantiate the abstract `Notification` class directly:



```java

Notification notification = new Notification("0241234567", "Hello");

```



The Java compiler rejected the statement with the following error:



```text

Notification is abstract; cannot be instantiated

```



This demonstrates that an abstract class cannot be instantiated directly. Its concrete subclasses must provide implementations of the required abstract methods.



The temporary statement was removed, and the original program compiled and executed successfully.



\### Sample Program Output



```text

===== STUDENT NOTIFICATION SERVICE =====



===== SENDING NOTIFICATIONS =====

Channel: SMS | Recipient: 0241234567 | Message: Your lecture starts at 8 AM. | Cost: GHS 0.05

Channel: SMS | Recipient: 0559876543 | Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10

FAILED: Invalid recipient for SMS

Channel: Email | Recipient: student@gmail.com | Message: Your assignment submission was... | Cost: GHS 0.00

Channel: Push Notification | Recipient: tok\_1234567890 | Message: You have a new notification. | Cost: GHS 0.00



Total Notification Cost: GHS 0.15



===== SCHEDULING NOTIFICATIONS =====

SMS scheduled for 2026-12-26 08:00 to 0241234567

SMS scheduled for 2026-12-26 08:00 to 0559876543

Email scheduled for 2026-12-26 08:00 to student@gmail.com

```

\### Explanation of Abstraction



Notification is an abstract class because it provides common

properties and methods shared by all notification types, including

the recipient, message and send() method. It also declares abstract

methods that its subclasses must implement according to their

specific notification channels.



Schedulable is an interface because it defines a common capability

that different notification classes can implement. It declares the

schedule() method without requiring the implementing classes to

share a common scheduling implementation.



SMS and Email notifications implement Schedulable, while Push

notifications do not because they are not required to support

scheduling.



\## 7. Compilation and Execution



Each question is stored in its own directory.



Compile and run each question separately from the project root:



\### Question 1 – Encapsulation



cd q1-encapsulation

javac \*.java

java WalletTest

cd ..



\### Question 2 – Inheritance



cd q2-inheritance

javac \*.java

java VehicleTest

cd ..



\### Question 3 – Polymorphism



cd q3-polymorphism

javac \*.java

java PayrollTest

cd ..



\### Question 4 – Abstraction



cd q4-abstraction

javac \*.java

java NotificationTest

cd ..

\## 8. Git and Version Control



Git was used to track the development of the assignment.



The project was organised into separate commits for the initial structure and the implementation of each OOP question.



The `.gitignore` file excludes compiled Java `.class` files and unnecessary IntelliJ IDEA configuration files.



\## 9. AI Use Declaration



AI tools, including ChatGPT, were used as learning aids during the development of this assignment.



The tools were used to:

\- Explain Java concepts and the four principles of Object-Oriented Programming.

\- Clarify compiler errors and assist in understanding why certain code statements were rejected.

\- Provide guidance on debugging, testing and documenting the project.



I take responsibility for understanding the submitted code, its functionality and the results produced by the test programs. I am also prepared to explain the implementation and demonstrate the programs during the laboratory assessment.



\## 10. Conclusion



This assignment provided practical experience in implementing the four fundamental principles of Object-Oriented Programming using Java.



Through the four projects, I gained experience in protecting data through encapsulation, reusing code through inheritance, implementing flexible behaviour through polymorphism, and designing systems using abstraction.



The assignment also provided practical experience in Java compilation, debugging, testing, and Git version control.



