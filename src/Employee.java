/*
 * Name: Dustin Peukert
 * Date: 4/26/26
 *
 * This abstract class serves as the base Employee class for the project.
 * It stores shared employee information and demonstrates abstraction by
 * providing common properties/methods while requiring child classes to
 * implement calculatePay(). It also implements the Payable interface.
 */

public abstract class Employee implements Payable {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String department;

    // Composition: Employee has a ContactInfo object
    private ContactInfo contactInfo;

    // Full constructor
    public Employee(int employeeId, String firstName, String lastName,
                    String department, ContactInfo contactInfo) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.contactInfo = contactInfo;
    }

    // No-arg constructor with safe default values
    public Employee() {
        this(0, "Unknown", "Unknown", "Unassigned",
             new ContactInfo("N/A", "N/A"));
    }

    // Partial constructor
    public Employee(int employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "Unassigned",
             new ContactInfo("N/A", "N/A"));
    }

    // Abstract method: every child class must define its own pay calculation
    @Override
    public abstract double calculatePay();

    // Getters and setters
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }

    // Shared output formatting for all employee types
    @Override
    public String toString() {
        return "Employee ID: " + employeeId + "\n"
             + "Name: " + firstName + " " + lastName + "\n"
             + "Department: " + department + "\n"
             + contactInfo;
    }
}