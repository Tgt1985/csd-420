import java.io.*;
import java.util.Random;


public class DataFile {
    public static void main(String[] args) throws java.io.IOException {
        java.io.File fileName = new java.io.fileName("data_file.txt");
        if (fileName.exists()) {
            System.out.println("File already exists - appending new numbers.");
        } else {
            System.out.println("Creating new file");
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) {
            Random random = new Random();
            System.out.println("Writing random numbers to " + fileName);

            for (int i = 0; i < 10; i++) {
                int num = random.nextInt(100);
                writer.print(num + " ");

            }
            writer.println();
            System.out.println("\nFile write completed.");

        } catch(IOException e) {
            System.out.println("Write error. " + e.getMessage());
        }


            // Read and display contents
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                System.out.println("\nReading from " + fileName + ".");
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.out.println("Read error:" + e.getMessage());
            }

        }
    }    
        

 


