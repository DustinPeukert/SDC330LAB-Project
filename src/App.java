/*
 * Name: Dustin Peukert
 * Date: 4/26/26
 *
 * This is the main application class for the Employee
 * Management System. It demonstrates inheritance,
 * composition, polymorphism, abstract classes,
 * interfaces, constructors, and access specifiers.
 */

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        // Polymorphism: all stored as Employee type
        ArrayList<Employee> employees = new ArrayList<Employee>();

        // Contact information objects (composition)
        ContactInfo contact1 = new ContactInfo("555-1234", "john@company.com");
        ContactInfo contact2 = new ContactInfo("555-5678", "sarah@company.com");
        ContactInfo contact3 = new ContactInfo("555-9999", "mike@company.com");

        // Full constructor examples
        Employee hourlyEmployee = new HourlyEmployee(
            1001, "John", "Smith", "Sales",
            contact1, 20.50, 40
        );

        Employee salariedEmployee = new SalariedEmployee(
            1002, "Sarah", "Johnson", "Management",
            contact2, 78000
        );

        Employee commissionEmployee = new CommissionEmployee(
            1003, "Mike", "Brown", "Marketing",
            contact3, 0.10, 15000
        );

        // Partial constructor examples
        Employee partialHourly = new HourlyEmployee(2001, "Default", "Hourly");
        Employee partialSalary = new SalariedEmployee(2002, "Default", "Salary");
        Employee partialCommission = new CommissionEmployee(2003, "Default", "Commission");

        // Add all employees to list
        employees.add(hourlyEmployee);
        employees.add(salariedEmployee);
        employees.add(commissionEmployee);
        employees.add(partialHourly);
        employees.add(partialSalary);
        employees.add(partialCommission);

        // Display all employees
        System.out.println("Dustin - Week 3 SDC330Lab Employee Management System\n");

        for (Employee employee : employees) {
            System.out.println(employee);
            System.out.println("-----------------------------------");
        }
    }
}