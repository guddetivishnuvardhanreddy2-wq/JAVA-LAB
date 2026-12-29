# Java Book Class – Constructor Overloading

## 📌 Project Description
This Java program demonstrates the concept of **Constructors and Constructor Overloading** using a `Book` class.

It creates book objects using different constructors and displays their details, including title, author, and price.

## 🎯 Objectives
- Understand default constructors.
- Understand parameterized constructors.
- Implement constructor overloading.
- Learn how to create objects in Java.
- Display object details using methods.

## 🛠️ Technologies Used
- **Programming Language:** Java
- **IDE:** Visual Studio Code
- **JDK:** Java Development Kit

## 📂 Project Structure

```text
Java-Book-Constructor/
│
├── Book.java
├── Book.class
└── README.md
```

## 💻 Concepts Implemented

### 1. Default Constructor
Initializes the book with default values:
- Title: Java Basics
- Author: Unknown
- Price: 300

### 2. Parameterized Constructor
Accepts three parameters:
- Book title
- Author name
- Book price

### 3. Overloaded Constructor
Accepts two parameters (title and price) and assigns the author as "Not Assigned".

### 4. Display Method
Displays the book details using `System.out.println()`.

## ▶️ How to Run the Program

**Step 1:** Open the project in Visual Studio Code.

**Step 2:** Open the terminal.

**Step 3:** Compile the Java program.

```bash
javac Book.java
```

**Step 4:** Execute the program.

```bash
java Book
```

## 📤 Expected Output

```text
Title: Java Basics
Author: Unknown
Price: 300.0
-------------------
Title: Python
Author: Guido
Price: 500.0
-------------------
Title: JavaScript
Author: Not Assigned
Price: 450.0
-------------------
```

## 📚 Learning Outcomes
- Gained practical knowledge of Java constructors.
- Understood constructor overloading.
- Learned object creation and initialization.
- Improved understanding of object-oriented programming (OOP).

## 👨‍💻 Conclusion
This program demonstrates how Java supports constructor overloading by allowing multiple constructors with different parameter lists in the same class. It helps understand object initialization and basic object-oriented programming concepts.
