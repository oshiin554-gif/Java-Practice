public class CheckSortedArray {

    public static boolean IsSorted(int[] arr) {
        int n = arr.length;

        // Check each adjacent element
        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1 - i; j++) {

                // If the current element is greater, array is not sorted
                if (arr[j] > arr[j + 1]) {
                    return false;
                }
            }
        }

        // If no elements are out of order, array is sorted
        return true;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };

        System.out.println(IsSorted(arr));
    }
}