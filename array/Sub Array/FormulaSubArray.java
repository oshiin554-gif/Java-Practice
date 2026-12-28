public class FormulaSubArray {
    public static void main(String args[]) {

        int arr[] = { 5, 10, 15, 20 };

        int n = arr.length;

        // Formula to calculate total possible subarrays: n * (n + 1) / 2
        int countSubArray = (int) n * (n + 1) / 2;

        // Print the total number of possible subarrays
        System.out.println("The total possible element of subarray is = " + countSubArray);
    }
}