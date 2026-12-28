public class SearchingElement {
    public static void FindandPrint(int arr[][]) {
        int target = 35;
        boolean found = false;

        // Traverse each row and column
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {

                // Check if the current element matches the target
                if (arr[i][j] == target) {
                    found = true;
                    System.out.println("Target found at row and column  " + "(" + i + "," + j + ")");
                }
            }

            // Stop searching if the target is found
            if (found) {
                break;
            }
        }

        // Print message if the target is not present
        if (!found) {
            System.out.println("The target was not found.");
        }
    }

    public static void main(String[] args) {
        int arr[][] = {
            {5, 10, 15},
            {20, 25, 30},
            {35, 40, 45}
        };

        FindandPrint(arr);
    }
}