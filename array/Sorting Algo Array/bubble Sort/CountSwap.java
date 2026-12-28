public class CountSwap {
    public static void main(String[] args) {
        int[] arr = { 4, 1, 3, 2 };
        int swap = 0;
        int n = arr.length;

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {

            // Compare adjacent elements
            for (int j = 0; j < n - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    // Count each swap
                    swap++;
                }
            }
        }

        // Print total number of swaps
        System.out.println(swap);
    }
}