
public class SubString {

    public static void Printmiddle(String name) {

        // Find the middle index of the string
        int middle = name.length() / 2;

        // Check whether the string length is even
        if (name.length() % 2 == 0) {

            // Print both middle characters
            for (int i = middle; i >= middle - 1; i--) {
                System.out.println(name.charAt(i));
            }

        } else {

            // Print the single middle character
            System.out.println(name.charAt(middle));
        }
    }

    public static void main(String[] args) {

        String name = "Oshin";
        Printmiddle(name);
    }
}
