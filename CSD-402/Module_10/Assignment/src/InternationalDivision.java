/*
 * Sean Dudley
 * CSD402 - Module 10
 * 11/16/2025
 */
public class InternationalDivision extends Division {
    protected String country;
    protected String language;

    // Construct an InternationalDivision Object with a country and language
    public InternationalDivision(String divisionName, int accountNumber, String country, String language) {
        super(divisionName, accountNumber);
        this.country = country;
        this.language = language;
    }

    // Use the abstract display method
    @Override
    public void display() {
        System.out.println();
        System.out.println("\n" + divisionName + "\nAccount Number: " + accountNumber + "\nCountry: " + country + "\nLanguage: " + language);

    }
}
