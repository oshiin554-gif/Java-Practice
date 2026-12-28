import java.util.*;

public class InputTarget {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        System.out.println("Enter the Target num.");
        int target = sc.nextInt();

        System.out.println("Enter the array numbers.");

        // Taking array input from the user
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Searching for the target number
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                found = true;
                break;
            }
        }

        // Displaying the search result
        if (found) {
            System.out.println("The target num is found = " + target);
        } else {
            System.out.println("The num is not in the list ");
        }

        sc.close();
    }
}