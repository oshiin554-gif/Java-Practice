public class AllNegative {
    public static void main(String args[]) {

        int arr[] = { -2, -3, -1, -4 };
        int currsum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            currsum = currsum + arr[i];

            // Reset current sum when it becomes negative
            if (currsum < 0) {
                currsum = -1;
            }

            // Update maximum subarray sum
            max = Math.max(currsum, max);
        }

        System.out.println("Our max subarray sum is " + max);
    }
}