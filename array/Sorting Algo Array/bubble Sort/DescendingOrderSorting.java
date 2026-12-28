public class DescendingOrderSorting {
    public static void main(String[] args) {
        int arr[] = { 5, 9, 3, 2, 10, 7 };
        int n = arr.length;

        // Bubble Sort in Descending Order
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                // Swap if the current element is smaller than the next element
                if (arr[j] < arr[j + 1]) {
                    int swap = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = swap;
                }
            }
        }

        // Print the sorted array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}