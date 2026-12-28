public class FindNumber {
    public static void main(String args[]) {
        int num[] = { 10, 30, 55, 70, 80 };

        int target = 100;

        // Assume the target is not found initially
        boolean found = false;

        // Traverse the array to check each element
        for (int i = 0; i < num.length; i++) {

            // Check if the current element matches the target
            if (num[i] == target) {

                // Set found to true if the target is present
                found = true;

                // Stop the loop once the target is found
                break;
            }
        }
        // Print the message if the target is found
        if (found) {
            System.out.println("The target is found" + target);
        } else {

            // Print the message if the target is not found
            System.out.println("The target is not in the list.");
        }
    }
}