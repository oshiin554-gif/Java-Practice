public class SumMaxMinSubarray {
    public static void main(String args[]) {

        int arr[] = { 2, 4, 6, 8 };

        int sum = 0;
        int maxsum = Integer.MIN_VALUE;
        int minsum = Integer.MAX_VALUE;

        // Generate all possible subarrays
        for (int i = 0; i < arr.length; i++) {

            // Set the ending index of the subarray
            for (int j = i; j < arr.length; j++) {

                // Print elements and calculate subarray sum
                for (int k = i; k <= j; k++) {

                    System.out.print(arr[k] + " ");

                    sum = sum + arr[k];

                    // Update maximum subarray sum
                    if (sum > maxsum) {
                        maxsum = sum;
                    }

                    // Update minimum subarray sum
                    if (sum < minsum) {
                        minsum = sum;
                    }
                }

                System.out.println();
                System.out.println("The sum of sub array is " + sum);
                System.out.println();

                // Reset sum for the next subarray
                sum = 0;
            }

            System.out.println();
        }

        // Print final minimum and maximum sums
        System.out.println("The min sum of the sub array is = " + minsum);
        System.out.println("The max sum of the sub array is = " + maxsum);
    }
}