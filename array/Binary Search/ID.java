import java.util.*;

public class ID {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int id[] = {101, 205, 310, 415, 520, 625};

        System.out.println("Enter the target that u want to find");
        int target = sc.nextInt();

        int left = 0;
        int right = id.length - 1;

        // Binary Search: Works on a sorted array
        while (left <= right) {

            // Find the middle index
            int mid = (left + right) / 2;

            // Check if the middle element matches the target
            if (id[mid] == target) {
                System.out.println("found the user target id at index = " + mid);
                break;
            }

            // Search in the right half
            else if (id[mid] < target) {
                left = mid + 1;
            }

            // Search in the left half
            else {
                right = mid - 1;
            }
        }

        sc.close();
    }
}