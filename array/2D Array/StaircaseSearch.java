
public class StaircaseSearch {

    public static boolean StaircaseSearchMatrix(int[][] matrix, int key) {

        // Start from the top-right corner
        int row = 0;
        int column = matrix[0].length - 1;

        // Continue searching while row and column are within boundaries
        while (row < matrix.length && column >= 0) {

            if (matrix[row][column] == key) {
                System.out.println("The key found at (" + row + "," + column + ")");
                return true;

            } else if (key < matrix[row][column]) {

                // Move left because the current element is greater than key
                column--;

            } else {

                // Move down because the current element is smaller than key
                row++;
            }
        }

        System.out.println("The key not found!");
        return false;
    }

    public static void main(String[] args) {

        int matrix[][] = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {27, 29, 37, 48},
            {32, 33, 39, 50}
        };

        int key = 100;
        StaircaseSearchMatrix(matrix, key);
    }
}
