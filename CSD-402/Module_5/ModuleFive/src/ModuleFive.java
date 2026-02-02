public class ModuleFive {

    // Main method
    public static void main(String[] args)  {
        // Create rows and columns
        int row = 4;
        int col = 4;

        // Create a Double  array and fill with random numbers

        double[][] arrayParam = new double[row][col];
        for (int i = 0; i < row; i++) {
             for (int j = 0; j < col; j++)  {
                arrayParam[i][j] = Math.random() * 5;
            }
        } 
            
        // Dispaly Double  arrayParam
        System.out.println("Here is the 4x4 double array: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.printf("%.2f ", arrayParam[i][j]);            
            }
            System.out.println();

        }    

        // Create an Int  array and fill with random numbers
        int[][] arrayParam1 = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arrayParam1[i][j] =(int) (Math.random() * 5);
            }
        }

        // Dispaly Int  arrayParam
        System.out.println("Here is the 4x4 int array: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arrayParam1[i][j]);
            }
            System.out.println();

        }     
            

        // Find the largest element
        int[] largestIJ = largestIJ(arrayParam);
        System.out.println("The Largest Double is at: [" + largestIJ[0] + "][" + largestIJ[1] + "]");
        System.out.println("The Largest Integer is at: [" + arrayParam1[largestIJ[0]][largestIJ[1]] + "]");

        // Find the smallest element
        int[] smallestIJ = smallestIJ(arrayParam);
        System.out.println("The Smallest Double is at: [" + smallestIJ[0] + "][" + smallestIJ[1] + "]");
        System.out.println("The Smallest Integer is at: [" + arrayParam1[smallestIJ[0]][smallestIJ[1]] + "]");            

        }

    // Find the largest double in the array
    public static int[] largestIJ(double[][] arrayParam) {
        int maxRow = 0;
        int maxCol = 0;
        double maxParam = arrayParam[0][0];

        for (int i = 0; i < arrayParam.length; i++){
            for (int j = 0; j < arrayParam.length; j++) {
                if (arrayParam[i][j] > maxParam) {
                    maxParam = arrayParam[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }
        return new int[]{maxRow, maxCol};
    }    

    
    // Find the largest int in the array
    public static int[] largestIJ(int[][] arrayParam) {
    
        int maxRow = 0;
        int maxCol = 0;
        int maxParam = arrayParam[0][0];

        for (int i = 0; i < arrayParam.length; i++) {
            for (int j = 0; j < arrayParam.length; j++) {
                if (arrayParam[i][j] > maxParam) {
                    maxParam = arrayParam[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }
        return new int[]{maxRow, maxCol};

    }    

    // Find the smallest double in the array
    public static int[] smallestIJ(double[][] arrayParam) {
    
        int minRow = 0;
        int minCol = 0;
        double minParam = arrayParam[0][0];

        for (int i = 0; i < arrayParam.length; i++) {
            for (int j = 0; j < arrayParam.length; j++) {
                if (arrayParam[i][j] < minParam) {
                    minParam = arrayParam[i][j];
                    minRow = i;
                    minCol = j;
                }
            }
        }
        return new int[]{minRow, minCol};
    }



    // Find the smallest int in the array
    public static int[] smallestIJ(int[][] arrayParam) {   
    
        int minRow = 0;
        int minCol = 0;
        int minParam = arrayParam[0][0];

        for (int i = 0; i < arrayParam.length; i++) {
            for (int j = 0; j < arrayParam.length; j++) {
                if (arrayParam[i][j] < minParam) {
                    minParam = arrayParam[i][j];
                    minRow = i;
                    minCol = j;
                }
            }
        }
        return new int[]{minRow, minCol};


    }
}
