public class SumOfSubarray {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 6, 1 };
        int sum = 0;

        // Select the starting index of the subarray
        for (int i = 0; i < arr.length; i++) {

            // Select the ending index of the subarray
            for (int j = i; j < arr.length; j++) {

                // Print elements and calculate the sum of the subarray
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                    sum = sum + arr[k];
                }

                // Print the sum of the current subarray
                System.out.println();
                System.out.println(sum);
                System.out.println();

                // Reset sum for the next subarray
                sum = 0;
            }
            System.out.println();
        }
    }
}