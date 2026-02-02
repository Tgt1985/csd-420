/*
 * Sean Dudley
 * CSD402 - Module 10
 * 11/16/2025
 */
public class DomesticDivision extends Division {
    private String state;


    // Construct a default DomesticDivision Object
    public DomesticDivision() {

    }

    // Construct an DomesticDivision Object which requires all fields
    public DomesticDivision(String divisionName, int accountNumber, String state) {
        super(divisionName, accountNumber);
        this.state = state;
    }

    // Use the abstract display method

    public void display() {
        System.out.println("The Domestic Division:");
        System.out.println("Division Name: " + divisionName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("State: " + state);
    
    }
}