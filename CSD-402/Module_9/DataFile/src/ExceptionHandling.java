import java.util.ArrayList;
import java.util.Scanner;

public class ExceptionHandling {
    public static void main(String[] args) {

        // Create Array & initiate scanner
        ArrayList<String> studentNames = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Add 10 Names to names ArrayList
        studentNames.add("Jason"); // 0
        studentNames.add("Victor"); // 1
        studentNames.add("Julie"); // 2
        studentNames.add("Susan"); // 3
        studentNames.add("Mark"); // 4
        studentNames.add("Kirkland"); // 5
        studentNames.add("David"); // 6
        studentNames.add("James"); // 7
        studentNames.add("Riley"); // 8
        studentNames.add("William"); // 9
        
        // Print the ArrayList
        System.out.println("List of Names:");
        
            for (String name:studentNames) {
                System.out.println("- " + name);
        }

            // Ask user if they would like to see an indexed name
            System.out.println("Would you like to see a name again? Enter 0-9 to see the name. ");

            String input = scanner.nextLine(); // Note 1
            Integer index = Integer.valueOf(input); // Integer for Wrapper class

            try {
                
            String name = studentNames.get(index);
            System.out.println("Name at index " + index + ":" + name); // Using Integer index (name)
            }catch (IndexOutOfBoundsException e) {
                System.out.println("Exception: Out of Bounds - index " + index + "does not exist.");
            }
    }

}



/*
 * Note 1 - https://stackoverflow.com/questions/18808068/java-arraylist-taking-user-input-of-multiple-typesint-string-etc-in-one-lin
 */