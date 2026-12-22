import java.util.*;

public class SumOf2DArray {
    public static void PrintSum(int arr[][]) {

        // import input method
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        // taking elements input from user
        System.out.println("Enter the elements : ");

        // loop for taking input elements from user
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // add loop for printing 2D array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {

                // adding each element into sum
                sum = sum + arr[i][j];
            }
        }
        // printing 2D array
        System.out.println("Print 2D array sum :");
        System.out.println(sum);
        sc.close();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating a 3-row and 2-column array
        int arr[][] = new int[3][2];
        PrintSum(arr);
        sc.close();
    }
}