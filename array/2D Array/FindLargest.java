public class FindLargest {
    public static void PrintLargestElement(int arr[][]) {

        // creating variables for maximum and minimum elements
        int max_Element = Integer.MIN_VALUE;
        int min_Element = Integer.MAX_VALUE;

        // traversing every row and column of 2D array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {

                // checking and updating the largest element
                if (arr[i][j] > max_Element) {
                    max_Element = arr[i][j];
                }

                // checking and updating the smallest element
                if (arr[i][j] < min_Element) {
                    min_Element = arr[i][j];
                }
            }
        }

        // printing largest and smallest elements
        System.out.println("Largest element = " + max_Element);
        System.out.println("Smallest element = " + min_Element);
    }

    public static void main(String[] args) {

        int arr[][] = {
            {10, 5, 15, 20},
            {30, 50, 2, 1},
            {5, 90, 25, 9}
        };

        PrintLargestElement(arr);
    }
}