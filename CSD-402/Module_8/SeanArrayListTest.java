import java.util.Scanner;
import java.util.ArrayList;



public class SeanArrayListTest {
    
    // If list is empty, return 0
    public static Integer max(ArrayList<Integer> NumberList) {

        if (NumberList.size() == 0) {
            return 0;
        }

       Integer max = NumberList.get(0);

        // Use a for loop to find the max value
        for (int i = 1; i < NumberList.size(); i++) {
            if (NumberList.get(i) > max) {
                max = NumberList.get(i);
            }
        }
        // Show the max value
        return max;
    }


    public static ArrayList<Integer> getInputList1() {
    
        // Create an empty ArrayLIst
        ArrayList<Integer> InputList1 = new ArrayList<>();

        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 5 integers 1-99 (enter 0 to stop) \nInputList1:");

        // Loop 5 times for user input

        for (int k = 1; k <= 5; k++) {
        Integer number = scanner.nextInt();

        // Stop if the user enters 0
        if(number == 0) {
            k--;
            continue;
        }

        // Add the number to the list
        InputList1.add(number);
        }

        return InputList1;
    }
    public static ArrayList<Integer> getInputList2() {

        // Create an empty ArrayLIst
        ArrayList<Integer> InputList2 = new ArrayList<>();

        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter 5 integers 1-99 (enter 0 to stop) \nInputList2:");

        // Loop 5 times for user input
        for (int k = 1; k <= 5; k++) {
            Integer number = scanner.nextInt();

            // Stop if the user enters 0
            if (number == 0) {
                k--;
                continue;
            }

            // Add the number to the list
            InputList2.add(number);
        }
        
        return InputList2;
        
   
    }

    public static ArrayList<Integer> getInputList3() {

        // Create an empty ArrayLIst
        ArrayList<Integer> InputList3 = new ArrayList<>();

        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter 5 integers 1-99 (enter 0 to stop) \nInputList3:");

        // Loop 5 times for user input
        for (int k = 0; k <= 5; k++) {
            Integer number = scanner.nextInt();

            // Only use 1-99 and Stop if the user enters 0
            if (number < 0 || number > 99) {
                System.out.println("Please enter integers between 1-99 only.");
                break;
            }
           if (number == 0) {
                k--;
                continue;
            }    
            

            // Add the number to the list
            InputList3.add(number);
        }

        return InputList3;

    }    

// Testing the methods
public static void main(String[] args) {

    System.out.println("Sean's ArrayList Test, for all 3 Input Lists");


    // Get input lists
    ArrayList<Integer> InputList1 = getInputList1();
    ArrayList<Integer> InputList2 = getInputList2();
    ArrayList<Integer> InputList3 = getInputList3(); 
    
    // Get max values for each list
    Integer max1 = max(InputList1);
    Integer max2 = max(InputList2);
    Integer max3 = max(InputList3);

    // Display results
    System.out.println("Input List 1:" + "\n" + InputList1 + "\nThe maximum value is: " + max1);
    System.out.println("Input List 2:" + "\n" + InputList2 + "\nThe maximum value is: " + max2);
    System.out.println("Input List 3:" + "\n" + InputList3 + "\nThe maximum value is: " + max3);        

    }
} 








