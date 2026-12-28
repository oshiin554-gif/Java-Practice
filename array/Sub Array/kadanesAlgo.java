public class kadanesAlgo {
    public static void main(String args[]) {
        int arr[] = { -2, -3, 4, -1, -2, 1, 5, -3 };

        int currsum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            // Add current element to current sum
            currsum = currsum + arr[i];

            if (currsum < 0) {
                // Reset current sum if it becomes negative
                currsum = 0;
            }

            // Update maximum subarray sum
            max = Math.max(currsum, max);
        }

        System.out.println("Our max subarray sum is " + max);
    }
}