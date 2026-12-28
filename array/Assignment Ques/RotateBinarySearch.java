public class RotateBinarySearch {
  public static void main(String[] args) {

    int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
    int target = 0;

    int left = 0;
    int right = arr.length - 1;

    // Continue searching while the search range is valid
    while (left <= right) {

      // Find the middle index
      int mid = (left + right) / 2;

      // Move mid to the next index
      mid = mid + 1;

      // Check if the middle element matches the target
      if (arr[mid] == target) {
        System.out.println("The target was found at the index = " + mid);
        break;

        // If the middle element is smaller, search the right side
      } else if (arr[mid] < target) {
        left = mid + 1;

        // Otherwise, search the left side
      } else {
        right = mid - 1;
      }
    }
  }
}