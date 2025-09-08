package Array_Objects_Review;

public class MultiplicationTable {

    public static void main(String[] args) {
        int rows = 10; // Number of rows in the multiplication table
        int columns = 10; // Number of columns in the multiplication table

        // Create a 2D array to hold the multiplication table
        int[][] multiplicationTable = new int[rows][columns];

        // Populate the 2D array with multiplication table values
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                multiplicationTable[row][column] = (row + 1) * (column + 1);
            }
        }

        // Print the multiplication table
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                System.out.print(multiplicationTable[row][column] + "\t");
            }
            System.out.println();
        }
    }
}

