public class AvgSum {
    public static void main(String args[]) {
        int arr[] = { 8, 3, 12, 5, 15, 7, 20, 2, 11 };

        int sum = 0;
        int count = 0;

        // Calculate the sum and count of array elements
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            count++;
        }

        // Calculate the average of array elements
        int avg = sum / count;
        System.out.println(avg);

        int sum1 = 0;

        // Find the sum of elements greater than average
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] > avg) {
                sum1 = sum1 + arr[j];
            }
        }

        System.out.println(sum1);
    }
}