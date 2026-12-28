public class PrintSubArray {
    public static void main(String args[]) {
        int arr[] = {5, 10, 15, 20};

        // Select the starting index of the subarray
        for (int i = 0; i < arr.length; i++) {

            // Select the ending index of the subarray
            for (int j = i; j < arr.length; j++) {

                // Print elements from starting index to ending index
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }

                // Move to the next line after printing a subarray
                System.out.println();
            }

            // Add an empty line after each starting index
            System.out.println();
        }
    }
}