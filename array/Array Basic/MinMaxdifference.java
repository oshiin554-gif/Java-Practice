public class MinMaxdifference {
    public static void main(String[] args) {
        int arr[] = {12, 5, 20, 8, 3};

        int max = arr[0];
        int min = arr[0];

        // Find the largest element
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println(max);

        // Find the smallest element
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] < min) {
                min = arr[j];
            }
        }
        System.out.println(min);

        // Calculate the difference between largest and smallest
        int difference = min - max;
        System.out.println("The difference between largest and smallest array list " + difference);
    }
}