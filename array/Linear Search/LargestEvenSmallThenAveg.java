public class LargestEvenSmallThenAveg {
    public static void main(String[] args) {

        int arr[] = {5, 18, 7, 24, 12, 9, 30, 16, 3, 22};

        int largest = Integer.MIN_VALUE;
        int index = Integer.MIN_VALUE;
        int sum = 0;

        // Calculate the sum of all array elements
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        // Calculate the average of the array
        int average = sum / 10;
        System.out.println("The average of the array list is = " + average);

        // Find the largest even number smaller than the average
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {

                if (arr[i] < average) {
                    largest = arr[i];
                    index = i;
                }
            }
        }

        // Print the largest even number and its index
        System.out.println("Largest value from arr is = " + largest);
        System.out.println("Index value of the largest num is = " + index);
    }
}