public class DescendingOrder {
    public static void PrintDescending(int[] arr) {
        int n = arr.length;
        // loop for comparison
        for (int i = 0; i < n - 1; i++) {
            // taking MaxIndex to compare Desending order
            int MaxIndex = i;
            // inner loop for comparison of MaxIndex to current j element
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[MaxIndex]) {
                    // putting that j element into MaxIndex
                    MaxIndex = j;
                }
            }
            // swapping element
            int temp = arr[i];
            arr[i] = arr[MaxIndex];
            arr[MaxIndex] = temp;

        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = { 14, 5, 20, 8, 3, 11 };
        PrintDescending(arr);
    }
}