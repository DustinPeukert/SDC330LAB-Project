/*
 * Name: Dustin Peukert
 * Date: 4/19/26
 *
 * This class extends Employee and represents an hourly
 * employee. It demonstrates inheritance and implements
 * the Payable interface for project week 2.
*/

public class HourlyEmployee extends Employee implements Payable {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(int employeeId, String firstName, String lastName,
                          String department, ContactInfo contactInfo,
                          double hourlyRate, double hoursWorked) {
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

    // Interface: this method is required by Payable
    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String toString() {
        return super.toString() + "\n"
                + "Employee Type: Hourly\n"
                + "Hourly Rate: $" + hourlyRate + "\n"
                + "Hours Worked: " + hoursWorked + "\n"
                + "Calculated Pay: $" + calculatePay();
    }
}