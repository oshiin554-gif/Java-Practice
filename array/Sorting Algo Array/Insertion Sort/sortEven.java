public class sortEven {

  public static void EvenElement(int[] arr) {

    // Traverse the array using Insertion Sort
    for (int i = 0; i < arr.length; i++) {

      int key = arr[i]; // Store the current element
      int j = i - 1;

      // Move greater elements to the right
      while (j >= 0 && arr[j] < key) {

        // Shift only even elements
        if (arr[j] % 2 == 0) {
          arr[j + 1] = arr[j];
          j--;
        }
      }

      // Place the key at its correct position
      arr[j + 1] = key;
    }

    // Print the sorted array
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  public static void main(String[] args) {

    int arr[] = { 5, 2, 5, 1, 2, 4 };

    EvenElement(arr);
  }
}