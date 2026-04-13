/*
 * Name: Dustin Peukert
 * Date: 4/12/26
 * 
 * This class stores contact information for an employee.
 * It is used to demonstrate composition in the project.
*/

public class ContactInfo {
    private String phoneNumber;
    private String emailAddress;

    public ContactInfo(String phoneNumber, String emailAddress) {
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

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
        return "Phone: " + phoneNumber + "\n" + "Email: " + emailAddress;
    }
}