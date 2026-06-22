/*
* Sean Dudley
* CSD420 - Module 2.2
* 6/21/2026
*/
package com.mycompany.writefile;

/*
 * Write
*/


import java.io.*;
import java.util.Random;
import java.util.Arrays;

public class WriteFile {
    public static void main(String[] args) throws IOException {
        
        // Create a Random Object Instance
        Random random = new Random();
        
        try (
            // Create Output Stream
            FileOutputStream fileOut = new FileOutputStream("SeanDudley.datafile.dat", true);
            DataOutputStream dataOut = new DataOutputStream(fileOut);    
        )   {
            
            // Create an array of 5 random integers and save to file
            int[] integers = new int[5];
            for (int i = 0; i < integers.length; i++) {
                
                integers[i] = random.nextInt(999);
                dataOut.writeInt(integers[i]);
            }    
            //System.out.println("The random integer array is " + Arrays.toString(integers));
             
            
            // Create an array of 5 random double values and save to file
            
            double[] doubles = new double[5];
            for (int i = 0; i < doubles.length; i++) {
                
                doubles[i] = random.nextDouble() * 50;
                dataOut.writeDouble(doubles[i]);
            
            }    
            //System.out.println("The random doubles array is " + Arrays.toString(doubles));
                        
        }
        
        
        

    }
}
