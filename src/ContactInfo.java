/*
 * Name: Dustin Peukert
 * Date: 4/26/26
 *
 * This class stores contact information for an employee.
 * It demonstrates composition because Employee objects use
 * ContactInfo objects. This class also uses constructor
 * overloading for flexibility.
 */

public class ContactInfo {
    private String phoneNumber;
    private String emailAddress;

    // Full constructor
    public ContactInfo(String phoneNumber, String emailAddress) {
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    // No-arg constructor
    public ContactInfo() {
        this("N/A", "N/A");
    }

    // Getters and setters
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public String toString() {
        return "Phone: " + phoneNumber + "\n"
             + "Email: " + emailAddress;
    }
}