import java.util.*;
public class RollNo {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Create an array to store 3 roll numbers
        int[] rollno = new int[3];

        // Take roll numbers as input
        for (int i = 0; i < rollno.length; i++) {
            System.out.println("Enter the roll num");
            rollno[i] = sc.nextInt();
        }

        // Search for the target roll number
        for (int i = 0; i < rollno.length; i++) {
            int target = sc.nextInt();

            // Check whether the current roll number matches the target
            if (rollno[i] == target) {
                System.out.println("The target is found " + target);
            }
        }

        sc.close();
    }
}