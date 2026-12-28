public class DescendingOrder {
     public static void PrintDescending(int[] arr) {

          // Insertion Sort in Descending Order
          for (int i = 0; i < arr.length; i++) {

               int key = arr[i]; // Store the current element
               int j = i - 1; // Start comparing with previous elements

               // Shift smaller elements one position to the right
               while (j >= 0 && arr[j] < key) {
                    arr[j + 1] = arr[j];
                    j--;
               }

               // Insert key at its correct position
               arr[j + 1] = key;
          }

          // Print the sorted array
          for (int i = 0; i < arr.length; i++) {
               System.out.print(arr[i] + " ");
          }
     }

     public static void main(String[] args) {
          int arr[] = { 5, 2, 5, 1, 2, 4 };

          PrintDescending(arr); // Call the sorting method
     }
}