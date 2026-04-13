/*
 * Name: Dustin Peukert
 * Date: 4/12/26
 * 
 * This is the main application file for project week 1.
 * It displays a title, welcome message, basic instructions, creates
 * employee objects with realistic information, and displays them.
*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // Project week/title/name indicator
        System.out.println("Project Week 1 - Employee Management Application");
        System.out.println("Dustin Peukert");
        System.out.println("-----------------------------------------------");

        // Welcome message and simple instructions
        System.out.println("Welcome to the Employee Management Application.");
        System.out.println("This is a basic version of the program.");
        System.out.println("It demonstrates inheritance and composition.");
        System.out.println("Press Enter to display sample employee information.");
        input.nextLine();

        // Composition: Employee objects contain ContactInfo objects
        ContactInfo contact1 = new ContactInfo("757-555-1234", "john.smith@company.com");
        ContactInfo contact2 = new ContactInfo("757-555-5678", "sarah.jones@company.com");

        // Inheritance: HourlyEmployee and SalariedEmployee are child classes of Employee
        HourlyEmployee emp1 = new HourlyEmployee(
            1001, "John", "Smith", "Warehouse", contact1, 18.50, 40
        );

        SalariedEmployee emp2 = new SalariedEmployee(
            1002, "Sarah", "Jones", "Human Resources", contact2, 62000
        );

        // Display the stored information
        System.out.println("\nEmployee 1 Information");
        System.out.println("----------------------");
        System.out.println(emp1);

        System.out.println("\nEmployee 2 Information");
        System.out.println("----------------------");
        System.out.println(emp2);

        input.close();
    }
}