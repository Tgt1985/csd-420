/*
 * Sean Dudley
 * CSD402 - Module 10
 * 11/16/2025
 */
public class UseDivision {
    public static void main(String[] args)   {

        // Create 2 instances with Classes from InternationalDivision and DomesticDivision
        InternationalDivision intDivison1 = new InternationalDivision("International Division 1 - Russia: ", 123456, "Russia", "Russian");
        InternationalDivision intDivison2 = new InternationalDivision("International Division 2 - Laos: ", 321456, "Asia", "Lao");
        
        DomesticDivision domDivision1 = new DomesticDivision("Domestic Division 1 - Florida: ", 123654, "Florida");
        DomesticDivision domDivision2 = new DomesticDivision("Domestic Division 2 - New York: ", 321654, "New York");    
        
        // Use display() to show all Divisions within the company

        System.out.println("Global Divisions: ");
        intDivison1.display();
        intDivison2.display();
        domDivision1.display();
        domDivision2.display();        
        
    }
}
