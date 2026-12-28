public class CountPairs {
    public static void main(String args[]) {

        int arr[] = { 2, 5, 7, 9 };

        // Get the total number of elements in the array
        int n = arr.length;

        // Formula to count total possible pairs: n * (n - 1) / 2
        int CountPair = (int) n * (n - 1) / 2;

        // Print the total number of pairs
        System.out.println("Total pairs found from the array are = " + CountPair);
    }
}