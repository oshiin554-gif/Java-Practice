public class ReverseCheckPalindrome {

    public static Boolean CheckPalindrome(StringBuilder sb, StringBuilder reversed) {

        // Assume the string is palindrome initially
        boolean isPalindrome = true;

        // Compare each character of the original and reversed strings
        for (int i = 0; i < sb.length(); i++) {

            if (sb.charAt(i) != reversed.charAt(i)) {
                isPalindrome = false;
                break;
            }
        }

        // Return true if both strings match, otherwise false
        return isPalindrome;
    }

    public static void main(String[] args) {

        // Create the original StringBuilder
        StringBuilder sb = new StringBuilder("java");

        // Create a copy and reverse it
        StringBuilder reversed = new StringBuilder(sb);
        reversed.reverse();

        // Check whether the original and reversed strings are equal
        Boolean result = CheckPalindrome(sb, reversed);

        if (result) {
            System.out.println("The given string is palindrome");
        } else {
            System.out.println("It is not a palindrome.");
        }
    }
}
