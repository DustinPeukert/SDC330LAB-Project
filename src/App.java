/*
 * Name: Dustin Peukert
 * Date: 4/19/26
 *
 * This is the main application file for project week 2.
 * It displays a title, welcome message, basic instructions,
 * creates employee objects with realistic information, and
 * demonstrates inheritance, composition, an interface,
 * and polymorphism.
*/

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // Project week/title/name indicator
        System.out.println("Project Week 2 - Employee Management Application");
        System.out.println("Dustin Peukert");
        System.out.println("-----------------------------------------------");

        // Welcome message and simple instructions
        System.out.println("Welcome to the Employee Management Application.");
        System.out.println("This week 2 version demonstrates inheritance, composition,");
        System.out.println("an interface, and polymorphism.");
        System.out.println("Press Enter to display sample employee information.");
        input.nextLine();

        // Composition: Employee objects contain ContactInfo objects
        ContactInfo contact1 = new ContactInfo("757-555-1234", "john.smith@company.com");
        ContactInfo contact2 = new ContactInfo("757-555-5678", "sarah.jones@company.com");
        ContactInfo contact3 = new ContactInfo("757-555-9012", "mike.turner@company.com");

        // Inheritance: child classes extend Employee
        HourlyEmployee emp1 = new HourlyEmployee(
            1001, "John", "Smith", "Warehouse", contact1, 18.50, 40
        );

        SalariedEmployee emp2 = new SalariedEmployee(
            1002, "Sarah", "Jones", "Human Resources", contact2, 62000
        );

        CommissionEmployee emp3 = new CommissionEmployee(
            1003, "Mike", "Turner", "Sales", contact3, 0.10, 8500
        );

        // Polymorphism: different employee objects stored in one Employee list
        ArrayList<Employee> employees = new ArrayList<Employee>();
        employees.add(emp1);
        employees.add(emp2);
        employees.add(emp3);

        System.out.println("\nAll Employee Information");
        System.out.println("------------------------");

        // Polymorphism: same method call works on different child class objects
        for (Employee employee : employees) {
            printEmployeeInfo(employee);
            System.out.println();
        }

        // Interface: objects can also be treated as Payable
        // This is mostly to show that it can be done as another implementation
        // of polymorphism. This will likely not be kept in the final submission.
        ArrayList<Payable> payableEmployees = new ArrayList<Payable>();
        payableEmployees.add(emp1);
        payableEmployees.add(emp2);
        payableEmployees.add(emp3);

        System.out.println("Calculated Pay Information");
        System.out.println("--------------------------");

        for (Payable payable : payableEmployees) {
            System.out.println("Pay Amount: $" + payable.calculatePay());
        }

        input.close();
    }

    public static void printEmployeeInfo(Employee employee) {
        System.out.println(employee);
    }
}