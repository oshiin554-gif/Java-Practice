public class CountNoPass {

    public static int CountPasses(int[] arr) {
        int passes = 0;
        int n = arr.length;

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {

            // Compare adjacent elements
            for (int j = 0; j < n - 1 - i; j++) {

                // Swap if the current element is greater
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

            // Count each complete pass
            passes++;
        }

        return passes;
    }

    public static void main(String[] args) {
        int arr[] = { 5, 3, 4, 1, 2 };

        System.out.println(CountPasses(arr));
    }
}