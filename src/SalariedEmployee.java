/*
 * Name: Dustin Peukert
 * Date: 4/12/26
 * 
 * This class extends Employee and represents a salaried
 * employee. This file demonstrates inheritance.
*/

public class SalariedEmployee extends Employee {
    private double annualSalary;

    public SalariedEmployee(int employeeId, String firstName, String lastName,
    String department, ContactInfo contactInfo, double annualSalary) {
        super(employeeId, firstName, lastName, department, contactInfo);
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) {
        this.annualSalary = annualSalary;
    }

    @Override
    public String toString() {
        return super.toString() + "\n"
        + "Employee Type: Salaried\n"
        + "Annual Salary: $" + annualSalary;
    }
}