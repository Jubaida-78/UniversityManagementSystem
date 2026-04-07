University Management System (Java OOP Project)

Project Overview
This project is a menu-driven console-based University Management System developed in Java using Object-Oriented Programming (OOP) principles.
It simulates the internal operations of a university by modeling real-world roles such as 
Founder, Vice Chancellor (VC), Treasurer, Registrar, Teacher, Student, Administrative Staff, Security Guard, and Bus Driver.
Each role is implemented as a class and performs specific responsibilities through a unified interface-based design.

Objectives
To apply core and advanced OOP concepts in a practical system
To model real-world university roles and responsibilities
To implement menu-driven interaction using Java console
To demonstrate clean, modular, and extensible program design
Key Functionalities
Role-Based System

Each class represents a real-world university role:
Role	Responsibility
Founder	Defines university vision
VC	Oversees overall university operations
Treasurer	Controls financial activities
Registrar	Controls exam-related processes
Teacher	Prepares questions and evaluates students
Student	Participates in exams based on fee status
Administrative Staff	Manages schedules
Security Guard	Verifies student access (fee-based entry)
Bus Driver	Handles transport (with threading simulation)
Menu-Driven Interaction

The system allows users to:
Add / Remove Students
Add / Remove Teachers
View Student & Teacher Lists
Dynamically manage data using ArrayList
Fee & Access Control Logic
Students with paid fees → Allowed in exam
Students with unpaid fees → Access denied
Security guard verifies eligibility before entry
Salary & Bonus System
Teacher salary is stored and used
Bonus is calculated using Java Math functions
OOP Concepts Implemented (Based on Actual Code)

Core Concepts
Encapsulation → Data stored in objects (Student, Teacher, etc.)
Inheritance → All classes extend Person
Polymorphism → displayInfo() and performance() overridden
Abstraction → Common structure via superclass + interface
Interface Usage
Duty interface defines:
void performance();
Implemented by all roles → ensures uniform behavior

Advanced Java Features Used
Feature	Implementation
ArrayList	Dynamic storage of students & teachers
Scanner	User input handling
Lambda Expression	removeIf() for deletion
Static Block & Method	Resource class initialization
Math Function	Bonus calculation using Math.round()
Exception Handling	try-catch-finally in Main
Multithreading	BusDriverMama implements Runnable
Upcasting/Downcasting	Through Person references
Pass by Value	Primitive example
Pass by Reference	Array example
Garbage Collection	System.gc() + finalize()
Access Modifiers	Controlled visibility across classes

Concurrency (Thread Example)
BusDriverMama class implements Runnable
Thread simulates concurrent execution:
Thread busThread = new Thread(bdm);
busThread.start();

Project Structure
University/
│
├── Person.java

├── Duty.java

├── Student.java

├── Teacher.java

├── Administrative.java

├── SecurityG.java

├── BusDriverMama.java

├── Founder.java

├── Treasurer.java

├── Register.java

├── VC.java

├── Resource.java

└── Main.java

How to Run
Open project in NetBeans / any Java IDE
Run Main.java
Use the console menu to interact with the system
Sample Menu
Menu:
1 - Add Student  
2 - Remove Student  
3 - Add Teacher  
4 - Remove Teacher  
5 - List Students  
6 - List Teachers  
0 - Exit

Technologies Used
Java (JDK 8+)
NetBeans IDE
Console-based interface

Academic Context
This project was developed as part of an Object-Oriented Programming (OOP) course.

The implementation follows a menu-driven programming approach inspired by “Tech with Bob”,
while strictly incorporating all required OOP concepts, real-world class modeling, and advanced Java features as per academic guidelines
according to the course instructor.

Author

Jubaida Begum

Department of Computer Science & Engineering

Leading University, Sylhet

Conclusion
This project demonstrates a comprehensive understanding of OOP concepts and Java programming, including both theoretical and practical implementations.
It serves as a foundational system that can be extended into GUI-based or database-driven applications in the future.
