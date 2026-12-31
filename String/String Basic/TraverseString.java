import java.util.Scanner;

public class TraverseString {

    public static void TraverseAndInput(String name) {

        // Traverse the string character by character
        for (int i = 0; i < name.length(); i++) {

            // Print each character using charAt()
            System.out.println(name.charAt(i));
        }
    }

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner sc = new Scanner(System.in);

        // Take the complete name as input, including spaces
        System.out.println("Enter the name: ");
        String name = sc.nextLine();

        TraverseAndInput(name);

        sc.close();
    }
}