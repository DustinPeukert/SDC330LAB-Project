/*
 * Name: Dustin Peukert
 * Date: 4/26/26
 *
 * This class represents hourly employees.
 * It inherits from Employee, uses constructor overloading,
 * and calculates pay based on hours worked multiplied by
 * hourly pay rate.
 */

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    // Full constructor
    public HourlyEmployee(int employeeId, String firstName, String lastName,
                          String department, ContactInfo contactInfo,
                          double hourlyRate, double hoursWorked) {
        super(employeeId, firstName, lastName, department, contactInfo);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Partial constructor
    public HourlyEmployee(int employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "Unassigned",
             new ContactInfo(), 0.0, 0.0);
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    @Override
    public String toString() {
        return "Hourly Employee\n"
             + super.toString() + "\n"
             + "Hourly Rate: $" + hourlyRate + "\n"
             + "Hours Worked: " + hoursWorked + "\n"
             + "Weekly Pay: $" + calculatePay() + "\n";
    }
}