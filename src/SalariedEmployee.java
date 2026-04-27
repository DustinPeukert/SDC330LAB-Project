/*
 * Name: Dustin Peukert
 * Date: 4/26/26
 *
 * This class represents salaried employees.
 * It inherits from Employee, uses constructor overloading,
 * and calculates pay based on annual salary.
 */

public class SalariedEmployee extends Employee {
    private double annualSalary;

    // Full constructor
    public SalariedEmployee(int employeeId, String firstName, String lastName,
                            String department, ContactInfo contactInfo,
                            double annualSalary) {
        super(employeeId, firstName, lastName, department, contactInfo);
        this.annualSalary = annualSalary;
    }

    // Partial constructor
    public SalariedEmployee(int employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "Unassigned",
             new ContactInfo(), 0.0);
    }

    @Override
    public double calculatePay() {
        return annualSalary / 52;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) {
        this.annualSalary = annualSalary;
    }

    @Override
    public String toString() {
        return "Salaried Employee\n"
             + super.toString() + "\n"
             + "Annual Salary: $" + annualSalary + "\n"
             + "Weekly Pay: $" + calculatePay() + "\n";
    }
}