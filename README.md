# Java Core + JUnit 5 Assignment
This repository contains solutions and unit tests for core Java programming concepts using ~~Java 8~~ Java 21 and **JUnit 5**.
The project demonstrates proper object-oriented design, exception handling, and unit testing with a modular structure separating **model**, **service**, and **test** layers.

<img width="93" height="28" alt="image" src="https://github.com/user-attachments/assets/f9b3c371-f791-45d6-9494-8e4934a9257d" /><img width="77" height="28" alt="image" src="https://github.com/user-attachments/assets/53526e9f-54bc-4554-8b3b-724ab7e1a53e" />

---

### Technology Used
- ~~Java 8~~ Java 21 _(because modern LTS versions provide better performance and tooling)_
- Maven _(for dependency management and build automation)_
- JUnit 5
- Object Oriented Programming (OOP)
- Exception Handling
- Collections Framework
- Parameterized Testing

---

### Folder Structure
```bash
├── pom.xml
├── src
│   ├── main
│   │   └── java
│   │       └── org
│   │           └── example
│   │               ├── model
│   │               │   ├── BankAccount.java
│   │               │   └── Student.java
│   │               ├── service
│   │               │   ├── StudentGradeCalculator.java
│   │               │   ├── MultiStudentGradeManager.java
│   │               │   ├── PasswordValidator.java
│   │               │   ├── TemperatureConverter.java
│   │               │   └── ShoppingCart.java
│   │               └── exception
│   │                   ├── InvalidMarksException.java
│   │                   ├── StudentNotFoundException.java
│   │                   ├── InvalidPasswordException.java
│   │                   └── InsufficientBalanceException.java
│   └── test
│       └── java
│           └── org
│               └── example
│                   ├── service
│                   │   ├── StudentGradeCalculatorTest.java
│                   │   ├── MultiStudentGradeManagerTest.java
│                   │   ├── PasswordValidatorTest.java
│                   │   ├── BankAccountTest.java
│                   │   ├── TemperatureConverterTest.java
│                   │   └── ShoppingCartTest.java
│                   └── parameterized
│                       └── StudentGradeParameterizedTest.java
└── target
```

### Module Functionality
This project is organized into three main layers:
- **model** -> Represents core data structures (POJO classes)
- **service** -> Contains business logic using core Java concepts
- **exception** -> Handles invalid operations using custom exceptions

Each module demonstrates a specific core Java concept.


#### 1. Student Grade Module
Related files are
```
model/Student.java  
service/StudentGradeCalculator.java  
service/StudentGradeCalculatorTest.java  
parameterized/StudentGradeParameterizedTest.java
```

**Purpose:** Demonstrates object-oriented design, collections, and grade calculation logic.

Functionalities
- Stores marks for a student
- Calculates average marks
- Determines PASS or FAIL based on average ≥ 40
- Prevents invalid marks using exception handling
- Supports parameterized testing for multiple scenarios

---

#### 2. Multi-Student Grade Manager Module
Related files are
```
service/MultiStudentGradeManager.java  
service/MultiStudentGradeManagerTest.java
```

**Purpose:** Demonstrates management of multiple objects using collections.

Functionalities
- Adds multiple students
- Stores marks per student independently
- Calculates individual student averages
- Determines PASS or FAIL per student
- Identifies the topper based on highest average marks

---

#### 3. Password Validator Module
Related files are
```
service/PasswordValidator.java  
service/PasswordValidatorTest.java
```

**Purpose:** Demonstrates input validation and string processing.

Functionalities
- Ensures password has minimum 8 characters
- Requires at least one uppercase letter
- Requires at least one digit
- Requires at least one special character
- Prevents weak passwords

---

#### 4. Bank Account Module
Related files are
```
model/BankAccount.java  
service/BankAccountTest.java
```

**Purpose:** Demonstrates encapsulation and secure state management.

Functionalities
- Stores account balance safely
- Supports deposit operations
- Supports withdrawal operations
- Prevents negative deposits
- Prevents withdrawal exceeding balance

---

#### 5. Temperature Converter Module
Related files are
```
service/TemperatureConverter.java  
service/TemperatureConverterTest.java
```

**Purpose:** Demonstrates business logic implementation and mathematical operations.

Functionalities
- Converts Celsius to Fahrenheit
- Converts Fahrenheit to Celsius
- Handles negative and extreme temperature values correctly

---

#### 6. Shopping Cart Module
Related files are
```
service/ShoppingCart.java  
service/ShoppingCartTest.java
```

**Purpose:** Demonstrates collection handling and aggregation logic.

Functionalities
- Adds items with price
- Removes items from cart
- Calculates total cart value
- Prevents removal of non-existent items
- Handles empty cart scenarios safely

---

## Testing
Each service is fully tested using **JUnit 5**.

Test coverage includes:
- Normal cases
- Edge cases
- Exception handling
- Invalid input validation
- Parameterized testing

Example test:
```java
assertEquals("PASS", calculator.getResult());
```

#### Running the tests

Clone the repository and run:

```
mvn clean install
mvn clean test
```

This project marks the completion of part 2/2 of the assignments related to Core Java and JUnit testing.
It demonstrates strong fundamentals in object-oriented programming, exception handling, and automated unit testing.
