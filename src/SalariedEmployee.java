/*
 * Name: Dustin Peukert
 * Date: 4/19/26
 *
 * This class extends Employee and represents a salaried
 * employee. It demonstrates inheritance and implements
 * the Payable interface for project week 2.
*/

public class SalariedEmployee extends Employee implements Payable {
    private double annualSalary;

    public SalariedEmployee(int employeeId, String firstName, String lastName,
                            String department, ContactInfo contactInfo,
                            double annualSalary) {
        super(employeeId, firstName, lastName, department, contactInfo);
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) {
        this.annualSalary = annualSalary;
    }

    // Interface: this method is required by Payable
    @Override
    public double calculatePay() {
        return annualSalary / 12.0;
    }

    @Override
    public String toString() {
        return super.toString() + "\n"
                + "Employee Type: Salaried\n"
                + "Annual Salary: $" + annualSalary + "\n"
                + "Monthly Pay: $" + calculatePay();
    }
}