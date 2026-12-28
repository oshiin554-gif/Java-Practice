public class SumPairs{
    public static void main(String args[]){
        int[] arr = {2, 8, 3, 7, 4, 6};

        // Outer loop selects the first element
        for(int i = 0; i < arr.length; i++){

            // Inner loop selects the next element
            for(int j = i + 1; j < arr.length; j++){

                // Check if the sum of both elements is 10
                if (arr[i] + arr[j] == 10){

                    // Print the pair whose sum is 10
                    System.out.println(arr[i] + "," + arr[j]);
                }
            }
        }
    }
}