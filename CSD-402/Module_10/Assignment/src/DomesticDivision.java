/*
 * Sean Dudley
 * CSD402 - Module 10
 * 11/16/2025
 */
public class DomesticDivision extends Division {
    protected String state;

    // Construct an DomesticDivision Object which requires all fields
    public DomesticDivision(String divisionName, int accountNumber, String state) {
        super(divisionName, accountNumber);
        this.state = state;
    }

    // Use the abstract display method
    @Override
    public void display() {
        System.out.println();
        System.out.println("\n" +  divisionName + "\nAccount Number: " + accountNumber + "\nState: " + state);
    }
}