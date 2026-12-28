public class SearchReturn {

    // Method to search the target element using Binary Search
    public static int Search(int[] arr) {

        int target = 50;

        // Initialize start and end positions
        int start = 0;
        int end = arr.length - 1;

        // Repeat until the element is found or the search range becomes empty
        while (start <= end) {

            // Find the middle index
            int mid = (start + end) / 2;

            // Check if the middle element is equal to the target
            if (arr[mid] == target) {
                return mid;

            // If middle element is greater, search in the left half
            } else if (arr[mid] > target) {
                end = mid - 1;

            // If middle element is smaller, search in the right half
            } else {
                start = mid + 1;
            }
        }

        // Return -1 if the target element is not found
        return -1;
    }

    public static void main(String[] args) {

        // Sorted array (Binary Search requires a sorted array)
        int arr[] = {10, 20, 30, 40, 50, 60, 70, 80};

        // Print the index of the target element
        System.out.println(Search(arr));
    }
}