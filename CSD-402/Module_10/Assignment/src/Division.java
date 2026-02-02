/*
 * Sean Dudley
 * CSD402 - Module 10
 * 11/16/2025
 */

public abstract  class Division {
    protected String divisionName;
    protected int accountNumber;

    // Construct a Division Object to include divisionName and accountNumber
    public Division(String divisionName, int accountNumber) {
        this.divisionName = divisionName;
        this.accountNumber = accountNumber;
    }

    // Create an Abstract display method to be used by subclasses
    public abstract void display();

}
