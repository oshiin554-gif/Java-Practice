
public class StringCompress {

    public static StringBuilder PrintCompress(String str) {

        // Stores the compressed string
        StringBuilder newStr = new StringBuilder("");

        // Traverse the original string
        for (int i = 0; i < str.length(); i++) {

            // Initialize count for each new character
            Integer count = 1;

            // Check whether the next character is the same
            // i < str.length() - 1 prevents index out of bounds
            while (i < str.length() - 1 &&
                    str.charAt(i) == str.charAt(i + 1)) {

                count++; // Increase frequency of repeated character
                i++; // Move to the next character
            }

            // Append the current character to the new string
            newStr.append(str.charAt(i));

            // Append frequency only if the character repeats
            if (count > 1) {
                newStr.append(count.toString());
            }
        }

        // Return the compressed string
        return newStr;
    }

    public static void main(String[] args) {

        // Original string
        String str = "aaabbcddee";

        // Print the compressed string
        System.out.println(PrintCompress(str));
    }
}
