/*
 * Name: Dustin Peukert
 * Date: 4/19/26
 *
 * This is the base Employee class. It stores general employee
 * information and is used to demonstrate inheritance.
*/

public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String department;

    // Composition: Employee has a ContactInfo object
    private ContactInfo contactInfo;

    public Employee(int employeeId, String firstName, String lastName,
                    String department, ContactInfo contactInfo) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.contactInfo = contactInfo;
    }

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

    @Override
    public String toString() {
        return "Employee ID: " + employeeId + "\n"
                + "Name: " + firstName + " " + lastName + "\n"
                + "Department: " + department + "\n"
                + contactInfo;
    }
}