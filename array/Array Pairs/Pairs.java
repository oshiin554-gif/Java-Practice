public class Pairs{
    public static void main(String args[]){
        int arr[] = { 2, 4, 6, 8};

        // Outer loop selects the first element of the pair
        for(int i = 0; i < arr.length; i++){

            // Inner loop selects the next element to form a pair
            for(int j = i + 1; j < arr.length; j++){

                // Print each unique pair
                System.out.println(arr[i] + "," + arr[j]);
            }
        }
    }
}