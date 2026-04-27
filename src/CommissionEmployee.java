/*
 * Name: Dustin Peukert
 * Date: 4/26/26
 *
 * This class represents commission employees.
 * It inherits from Employee, uses constructor overloading,
 * and calculates pay based on total sales multiplied by
 * commission rate.
 */

public class CommissionEmployee extends Employee {
    private double commissionRate;
    private double totalSales;

    // Full constructor
    public CommissionEmployee(int employeeId, String firstName, String lastName,
                              String department, ContactInfo contactInfo,
                              double commissionRate, double totalSales) {
        super(employeeId, firstName, lastName, department, contactInfo);
        this.commissionRate = commissionRate;
        this.totalSales = totalSales;
    }

    // Partial constructor
    public CommissionEmployee(int employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "Unassigned",
             new ContactInfo(), 0.0, 0.0);
    }

    @Override
    public double calculatePay() {
        return totalSales * commissionRate;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    @Override
    public String toString() {
        return "Commission Employee\n"
             + super.toString() + "\n"
             + "Commission Rate: " + commissionRate + "\n"
             + "Total Sales: $" + totalSales + "\n"
             + "Commission Pay: $" + calculatePay() + "\n";
    }
}