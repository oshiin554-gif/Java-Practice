public class SortAnArray {
    public static void main(String[] args) {
        int arr[] = { 7, 4, 9, 2 };

        // Outer loop controls the number of passes
        for (int i = 0; i < arr.length - 1; i++) {

            // Inner loop compares adjacent elements
            for (int j = 0; j < arr.length - 1 - i; j++) {

                // Swap elements if they are in the wrong order
                if (arr[j] > arr[j + 1]) {
                    int swap = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = swap;
                }
            }
        }

        // Print the sorted array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}