public class targetReturn {

    // Method to search the target element and return its index
    public static int Search(int[] arr) {
        int target = 45;

        // Traverse the array to find the target
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                // Return the index if target is found
                return i;
            }
        }
        // Return -1 if target is not found
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 10, 25, 30, 45, 50 };

        // Print the index of the target element
        System.out.println(Search(arr));
    }
}