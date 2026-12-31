import java.util.*;

public class EqualsAndEqualIgnore {
    public static void compareTwoString(String name1, String name2) {

        System.out.println("(comparing strings using equals method ).");

        //// using equals method for comparing strings
        if (name1.equals(name2)) {
            System.out.println("Both name are euals.");
        } else {
            System.out.println("enter valid strings.");
        }

        System.out.println("( comparing string using equalsIgnoreCase ).");
        // using equalsIgnoreCase method for comparing strings
        if (name1.equalsIgnoreCase(name2)) {
            System.out.println("The username matched.");
        } else {
            System.out.println("The username is invalid!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // taking user input for name one
        System.out.println("Enter name 1 : ");
        String name1 = sc.nextLine();

        // taking user input for name two
        System.out.println("Enter name 2 :  ");
        String name2 = sc.nextLine();

        // calling the method
        compareTwoString(name1, name2);
        sc.close();
    }
}