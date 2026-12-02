
import java.util.HashMap;
import java.util.Scanner;

// Employee Class
class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("-------------------------");
    }
}

// Main Class
public class Main {

    // Employee HashMap
    static HashMap<Integer, Employee> employees = new HashMap<>();

    // Add Employee
    static void addEmployee(Employee employee) {

        if (employees.containsKey(employee.id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        employees.put(employee.id, employee);
        System.out.println("Employee added successfully!");
    }

    // Search Employee
    static void searchEmployee(int id) {

        Employee employee = employees.get(id);

        if (employee != null) {
            System.out.println("Employee Found!");
            employee.display();
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Update Employee
    static void updateEmployee(int id, String name,
                               String department, double salary) {

        Employee employee = employees.get(id);

        if (employee != null) {

            employee.name = name;
            employee.department = department;
            employee.salary = salary;

            System.out.println("Employee updated successfully!");

        } else {
            System.out.println("Employee not found!");
        }
    }

    // Delete Employee
    static void deleteEmployee(int id) {

        if (employees.containsKey(id)) {
            employees.remove(id);
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Display All Employees
    static void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees available!");
            return;
        }

        for (Employee employee : employees.values()) {
            employee.display();
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    addEmployee(new Employee(id, name, department, salary));
                    break;

                case 2:
                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = sc.nextInt();

                    searchEmployee(searchId);
                    break;

                case 3:
                    System.out.print("Enter Employee ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    updateEmployee(updateId, newName,
                            newDepartment, newSalary);
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = sc.nextInt();

                    deleteEmployee(deleteId);
                    break;

                case 5:
                    displayEmployees();
                    break;

                case 6:
                    System.out.println("Thank you for using Employee Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
