public class PrefixAlgo {
    public static void main(String[] args) {

        int arr[] = { 1, -2, 6, -1, 3 };

        int currsum = 0;
        int maxsum = Integer.MIN_VALUE;

        // Create a prefix array
        int prefix[] = new int[arr.length];

        // First prefix sum is equal to the first array element
        prefix[0] = arr[0];

        // Calculate prefix sum for every index
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Generate all possible subarrays
        for (int i = 0; i < arr.length; i++) {

            int start = i;

            for (int j = i; j < arr.length; j++) {

                int end = j;

                // Calculate subarray sum using prefix sum
                currsum = start == 0
                        ? prefix[end]
                        : prefix[end] - prefix[start - 1];

                // Update maximum sum if current sum is greater
                if (maxsum < currsum) {
                    maxsum = currsum;
                }
            }
        }

        System.out.println("Our max sum is " + maxsum);
    }
}