import java.util.*;

public class UsingSizeOf {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40};

        // Copy the original array into a new array of size 6
        // The extra positions will contain default value 0
        int copy[] = Arrays.copyOf(arr, 6);

        // Add new elements to the copied array
        copy[4] = 50;
        copy[5] = 60;

        // Print the original array (unchanged)
        System.err.println("Original: " + Arrays.toString(arr));

        // Print the copied array with new elements
        System.err.println("Copy arr: " + Arrays.toString(copy));
    }
}