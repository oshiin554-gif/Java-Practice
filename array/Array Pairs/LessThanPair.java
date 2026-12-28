public class LessThanPair{
    public static void main(String args[]){
        int arr[]= {2, 5, 3, 7};

        // Outer loop selects the first element
        for (int i = 0; i < arr.length; i++){

            // Check if the current element is less than 5
            if(arr[i] < 5){

                // Inner loop selects the elements after the current element
                for(int j = i + 1; j < arr.length; j++){

                    // Print the pair of elements
                    System.out.println(arr[i] + "," + arr[j]);
                }
            }
        }
    }
}