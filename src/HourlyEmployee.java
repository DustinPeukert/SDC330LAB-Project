/*
 * Name: Dustin Peukert
 * Date: 4/12/26
 * 
 * This class extends Employee and represents an hourly
 * employee. This file demonstrates inheritance.
*/

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(int employeeId, String firstName, String lastName,
    String department, ContactInfo contactInfo, double hourlyRate, double hoursWorked) {
        super(employeeId, firstName, lastName, department, contactInfo);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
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
        return super.toString() + "\n"
        + "Employee Type: Hourly\n"
        + "Hourly Rate: $" + hourlyRate + "\n"
        + "Hours Worked: " + hoursWorked;
    }
}