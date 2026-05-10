/*
 * Name: Dustin Peukert
 * Date: 5/9/26
 *
 * This is the main application class for Week 5.
 * It demonstrates user-driven CRUD operations using a menu.
 */

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        final String dbName = "DustinEmployees.db";

        System.out.println("Dustin - Week 5 SDC330Lab Employee Management System");
        System.out.println("Welcome! This program lets users perform employee CRUD operations using SQLite.\n");

        Connection conn = SQLiteDatabase.connect(dbName);

        if (conn != null) {
            if (EmployeeDb.createTable(conn)) {
                int choice;

                do {
                    printMenu();
                    choice = getIntInput("Enter your choice: ");

                    switch (choice) {
                        case 1:
                            addEmployee(conn);
                            break;
                        case 2:
                            viewAllEmployees(conn);
                            break;
                        case 3:
                            viewSingleEmployee(conn);
                            break;
                        case 4:
                            updateEmployee(conn);
                            break;
                        case 5:
                            deleteEmployee(conn);
                            break;
                        case 6:
                            System.out.println("Exiting program...");
                            break;
                        default:
                            System.out.println("Invalid menu choice. Please try again.\n");
                    }
                } while (choice != 6);
            }
        }

        input.close();
    }

    private static void printMenu() {
        System.out.println("\nEmployee Management Menu");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. View One Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Exit");
    }

    private static void addEmployee(Connection conn) {
        Employee employee = createEmployeeFromUserInput();
        EmployeeDb.addEmployee(conn, employee);
        System.out.println("Employee added successfully.\n");
    }

    private static void viewAllEmployees(Connection conn) {
        ArrayList<Employee> employees = EmployeeDb.getAllEmployees(conn);

        if (employees.size() == 0) {
            System.out.println("No employees found.\n");
        } else {
            printEmployees(employees);
        }
    }

    private static void viewSingleEmployee(Connection conn) {
        int employeeId = getIntInput("Enter employee ID to search: ");
        Employee employee = EmployeeDb.getEmployee(conn, employeeId);
        printEmployee(employee);
    }

    private static void updateEmployee(Connection conn) {
        System.out.println("Enter the updated employee information.");

        Employee employee = createEmployeeFromUserInput();
        EmployeeDb.updateEmployee(conn, employee);

        System.out.println("Employee updated successfully.\n");
    }

    private static void deleteEmployee(Connection conn) {
        int employeeId = getIntInput("Enter employee ID to delete: ");
        EmployeeDb.deleteEmployee(conn, employeeId);
        System.out.println("Employee deleted successfully.\n");
    }

    private static Employee createEmployeeFromUserInput() {
        int employeeId = getIntInput("Enter employee ID: ");

        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter department: ");
        String department = input.nextLine();

        System.out.print("Enter phone number: ");
        String phoneNumber = input.nextLine();

        System.out.print("Enter email address: ");
        String emailAddress = input.nextLine();

        ContactInfo contactInfo = new ContactInfo(phoneNumber, emailAddress);

        System.out.println("\nEmployee Type");
        System.out.println("1. Hourly Employee");
        System.out.println("2. Salaried Employee");
        System.out.println("3. Commission Employee");

        int employeeType = getIntInput("Enter employee type: ");

        if (employeeType == 1) {
            double hourlyRate = getDoubleInput("Enter hourly rate: ");
            double hoursWorked = getDoubleInput("Enter hours worked: ");
            return new HourlyEmployee(employeeId, firstName, lastName, department, contactInfo, hourlyRate, hoursWorked);
        } else if (employeeType == 2) {
            double annualSalary = getDoubleInput("Enter annual salary: ");
            return new SalariedEmployee(employeeId, firstName, lastName, department, contactInfo, annualSalary);
        } else {
            double commissionRate = getDoubleInput("Enter commission rate: ");
            double totalSales = getDoubleInput("Enter total sales: ");
            return new CommissionEmployee(employeeId, firstName, lastName, department, contactInfo, commissionRate, totalSales);
        }
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        int value = input.nextInt();
        input.nextLine();

        return value;
    }

    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        double value = input.nextDouble();
        input.nextLine();

        return value;
    }

    private static void printEmployees(ArrayList<Employee> employees) {
        for (Employee employee : employees) {
            printEmployee(employee);
        }
    }

    private static void printEmployee(Employee employee) {
        System.out.println(employee);
    }
}