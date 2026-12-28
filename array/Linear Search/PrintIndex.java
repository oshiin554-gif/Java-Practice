public class PrintIndex {
    public static void main(String args[]) {
        int arr[] = {20, 50, 60, 22, 10, 90};
        int target = 90;

        // Traverse the array to find the target element
        for (int i = 0; i < arr.length; i++) {

            // Check if the current element matches the target
            if (arr[i] == target) {
                System.out.println("The index num of the target " + target + " is = " + i);

                // Stop the loop once the target is found
                break;
            }
        }
    }
}