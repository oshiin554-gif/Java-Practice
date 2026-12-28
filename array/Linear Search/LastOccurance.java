public class LastOccurance {
    public static void main(String[] args) {
        int arr[] = {7, 4, 12, 9, 4, 15, 4, 20};
        int target = 4;

        int last_Occur = Integer.MIN_VALUE;

        // Traverse the array to find the last occurrence of the target
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                last_Occur = i; // Update the index whenever the target is found
            }
        }

        // Print the last occurrence index
        System.out.println("Last index of the value is = " + last_Occur);
    }
}