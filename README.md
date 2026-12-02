
## Objective
To build an Employee Lookup System using Java HashMap and understand key-value data structures and hashing.

## Description
Developed a console-based Employee Management System using HashMap to store and manage employee records. Employee IDs are used as unique keys for fast retrieval and management of employee details.

## Features

- **Add Employee:** Add new employee records with unique employee IDs.
- **Search Employee:** Search employee details using Employee ID.
- **Update Employee:** Update existing employee information.
- **Delete Employee:** Remove employee records using Employee ID.
- **Display Employees:** Display all stored employee records.
- **Duplicate ID Validation:** Prevent adding employees with existing IDs.

## Concepts Used

- Java HashMap
- Key-Value Pairs
- Java Collections Framework
- Classes and Objects
- Constructors
- Methods
- Conditional Statements
- Scanner Class
- Hashing

## Implementation

Used the following HashMap:

```java
HashMap<Integer, Employee> employees = new HashMap<>();
```

Here:
- Integer represents the Employee ID (Key).
- Employee represents the employee details (Value).

## HashMap Operations

| Operation | Method Used |
|---|---|
| Add Employee | put() |
| Search Employee | get() |
| Update Employee | Updating object fields |
| Delete Employee | remove() |
| Check Duplicate ID | containsKey() |
| Display Employees | values() |

## Sample Output

```text
===== EMPLOYEE MANAGEMENT SYSTEM =====
1. Add Employee
2. Search Employee
3. Update Employee
4. Delete Employee
5. Display All Employees
6. Exit

Enter your choice: 1

Enter Employee ID: 101
Enter Employee Name: Sakshi
Enter Department: IT
Enter Salary: 25000

Employee added successfully!
```

## Technologies Used

- Programming Language: Java
- IDE: IntelliJ IDEA
- Data Structure: HashMap

## Key Learnings

- Learned how HashMap stores data in key-value pairs.
- Understood hashing and fast data retrieval.
- Practiced adding, searching, updating, and deleting employee records.
- Learned how to prevent duplicate keys.
- Improved understanding of Java Collections Framework.

## Conclusion

Successfully implemented a HashMap-Based Employee Lookup System using Java. This project helped in understanding key-value data structures, hashing, and efficient employee record management.