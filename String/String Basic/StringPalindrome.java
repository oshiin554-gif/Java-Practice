import java.util.*;

public class StringPalindrome {

    public static boolean isPalindrome(String str) {

        // Check characters from both ends up to the middle
        for (int i = 0; i < str.length() / 2; i++) {

            int n = str.length();

            // Compare characters from the beginning and end
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }

        // Return true if all corresponding characters match
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name:");
        String str = sc.nextLine();

        System.out.println(isPalindrome(str));

        sc.close();
    }
}