public class PrintTwoElement {
    public static void main(String args[]) {
        int arr[] = { 5, 10, 15, 20 };

        // Outer loop selects the starting index
        for (int i = 0; i < arr.length; i++) {

            // Selects the next element
            for (int j = i + 1; j < i + 2; j++) {

                // Prints two consecutive elements
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }
}