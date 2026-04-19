/*
 * Name: Dustin Peukert
 * Date: 4/19/26
 *
 * This class extends Employee and represents a commission
 * employee. It demonstrates inheritance and implements
 * the Payable interface for project week 2.
*/

public class CommissionEmployee extends Employee implements Payable {
    private double commissionRate;
    private double totalSales;

    public CommissionEmployee(int employeeId, String firstName, String lastName,
                              String department, ContactInfo contactInfo,
                              double commissionRate, double totalSales) {
        super(employeeId, firstName, lastName, department, contactInfo);
        this.commissionRate = commissionRate;
        this.totalSales = totalSales;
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

    // Interface: this method is required by Payable
    @Override
    public double calculatePay() {
        return totalSales * commissionRate;
    }

    @Override
    public String toString() {
        return super.toString() + "\n"
                + "Employee Type: Commission\n"
                + "Commission Rate: " + (commissionRate * 100) + "%\n"
                + "Total Sales: $" + totalSales + "\n"
                + "Commission Pay: $" + calculatePay();
    }
}