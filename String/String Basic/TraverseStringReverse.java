import java.util.*;

public class TraverseStringReverse {

    public static void ReverseString(String name) {

        System.out.println("After reversing the name is:");

        // Traverse the string from the last index to the first index
        for (int i = name.length() - 1; i >= 0; i--) {

            // Print each character using charAt()
            System.out.println(name.charAt(i));
        }
    }

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner sc = new Scanner(System.in);

        // Take the name as input
        System.out.println("Enter the name for reversing:");
        String name = sc.nextLine();

        ReverseString(name);

        sc.close();
    }
}