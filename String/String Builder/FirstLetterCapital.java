
public class FirstLetterCapital {
    public static String ToUpperCase(String str) {

        // Create a StringBuilder to store the updated string
        StringBuilder sb = new StringBuilder(" ");

        // Convert the first character of the string into uppercase
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        // Traverse the string character by character
        for (int i = 0; i < str.length(); i++) {

            // Check whether the current character is a space
            // and ensure that a character exists after the space
            if (str.charAt(i) == ' ' && i < str.length() - 1) {

                // Append the space to the StringBuilder
                sb.append(str.charAt(i));

                // Move to the next character (first letter of the next word)
                i++;

                // Convert that character into uppercase and append it
                sb.append(Character.toUpperCase(str.charAt(i)));

            } else {

                // Append the remaining characters without changing them
                sb.append(str.charAt(i));
            }
        }

        // Return the final capitalized string
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = " i am oshin, learning JAVA";

        // Call the method and print the result
        System.out.println(ToUpperCase(str));
    }
}
