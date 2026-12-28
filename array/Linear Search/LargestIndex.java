public class LargestIndex {
  public static void main(String[] args) {
    int arr[] = { 15, 7, 22, 9, 31, 18 };

    // Stores the largest value
    int largest = Integer.MIN_VALUE;

    // Stores the index of the largest value
    int index = Integer.MIN_VALUE;

    // Traverse the array to find the largest element
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > largest) {
        // Update the largest value
        largest = arr[i];
        // Store its index
        index = i;
      }
    }

    System.out.println("Largest value from arr is = " + largest);
    System.out.println("Index value of the largest num is = " + index);
  }
}