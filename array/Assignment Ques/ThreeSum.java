public class ThreeSum {
    public static void main(String[] args) {
        int num[] = {-1, 0, 1, 2, -1, -4};
        int sum = 0;

        // First loop selects the first element
        for (int i = 0; i < num.length; i++) {

            // Second loop selects the second element
            for (int j = i + 1; j < num.length; j++) {

                // Third loop selects the third element
                for (int k = j + 1; k < num.length; k++) {

                    // Calculate the sum of three elements
                    sum = num[i] + num[j] + num[k];

                    // Check if the sum of three elements is zero
                    if (sum == 0) {
                        System.out.println(num[i] + " " + num[j] + " " + num[k]);
                    }
                }
            }
        }
    }
}