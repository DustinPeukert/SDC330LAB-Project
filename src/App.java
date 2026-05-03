/*
 * Name: Dustin Peukert
 * Date: 5/3/26
 *
 * This is the main application class for Week 4.
 * It demonstrates storing Employee objects in a SQLite database
 * and performing CRUD operations.
 */

import java.sql.Connection;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        final String dbName = "DustinEmployees.db";

        System.out.println("Dustin - Week 4 SDC330Lab Employee Management System");
        System.out.println("Welcome! This program demonstrates employee database storage using SQLite.\n");

        Connection conn = SQLiteDatabase.connect(dbName);

        if (conn != null) {
            if (EmployeeDb.createTable(conn)) {
                // Create employee objects
                ContactInfo contact1 = new ContactInfo("555-1234", "john@company.com");
                ContactInfo contact2 = new ContactInfo("555-5678", "sarah@company.com");
                ContactInfo contact3 = new ContactInfo("555-9999", "mike@company.com");

                Employee employee1 = new HourlyEmployee(
                    1001, "John", "Smith", "Sales",
                    contact1, 20.50, 40
                );

                Employee employee2 = new SalariedEmployee(
                    1002, "Sarah", "Johnson", "Management",
                    contact2, 78000
                );

                Employee employee3 = new CommissionEmployee(
                    1003, "Mike", "Brown", "Marketing",
                    contact3, 0.10, 15000
                );

                Employee employee4 = new HourlyEmployee(
                    1004, "Lisa", "Davis", "Support",
                    new ContactInfo("555-7777", "lisa@company.com"),
                    18.75, 35
                );

                // CREATE
                EmployeeDb.addEmployee(conn, employee1);
                EmployeeDb.addEmployee(conn, employee2);
                EmployeeDb.addEmployee(conn, employee3);
                EmployeeDb.addEmployee(conn, employee4);

                // READ ALL
                System.out.println("All Employees in Database:\n");
                printEmployees(EmployeeDb.getAllEmployees(conn));

                // READ SINGLE INVALID
                System.out.println("Get Employee Using Invalid ID:\n");
                printEmployee(EmployeeDb.getEmployee(conn, -5));

                // UPDATE
                Employee updatedEmployee = new SalariedEmployee(
                    1002, "Sarah", "Williams", "Executive Management",
                    new ContactInfo("555-5678", "sarah@company.com"),
                    85000
                );

                EmployeeDb.updateEmployee(conn, updatedEmployee);

                System.out.println("Updated Employee:\n");
                printEmployee(EmployeeDb.getEmployee(conn, 1002));

                // DELETE
                EmployeeDb.deleteEmployee(conn, 1003);

                // READ ALL AFTER DELETE
                System.out.println("All Employees After Delete:\n");
                printEmployees(EmployeeDb.getAllEmployees(conn));
            }
        }
    }

    private static void printEmployees(ArrayList<Employee> employees) {
        for (Employee employee : employees) {
            printEmployee(employee);
            System.out.println("----------------------------------");
        }
    }

    private static void printEmployee(Employee employee) {
        System.out.println(employee);
    }
}