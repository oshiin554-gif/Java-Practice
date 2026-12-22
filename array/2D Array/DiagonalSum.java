public class DiagonalSum {
    public static void PrintdiagonalSum(int arr[][]) {
        // initializing sum
        int sum = 0;

        // running loop for primary diagonal
        // top left to bottom right
        for (int i = 0; i < arr.length; i++) {

            // sum of [i][i] to add element according to loop
            sum += arr[i][i];
        }

        // printing final sum
        System.out.println("Sum of diagonal from top left to bottom right = " + sum);

        // reinitializing sum
        sum = 0;

        // running loop for secondary diagonal
        // top right to bottom left
        for (int i = 0; i < arr.length; i++) {

            // sum of arr[0][2] [3 - 1 - 0] for diagonally sum
            sum += arr[i][arr.length - 1 - i];
        }

        // printing secondary sum
        System.out.println("Sum of secondary diagonal from to right ot bottom left =  " + sum);
    }

    public static void main(String[] args) {
        int arr[][] = {
                { 10, 20, 30 },
                { 40, 50, 60 },
                { 70, 80, 90 }
        };
        PrintdiagonalSum(arr);
    }
}
