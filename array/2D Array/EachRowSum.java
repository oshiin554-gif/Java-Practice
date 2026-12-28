public class EachRowSum{
    public static void RowSum(int arr[][]){

        //creating variable name sum
        int sum = 0;

        //traverse through every  row and column 
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){

                // adding every row sum
                sum += arr[i][j];
            }

            //printing row sum after every iteration
            System.out.println("Sum of rows " + i + " after iteration  is : " + sum );

            //convert sum to 0 agian for adding the value again in ssecond iteration
            sum = 0;
        }

    }
    public static void main(String[] args) {

        //decraling 2D array
        int arr[][]= {
            {5, 5, 10},
            {20, 20},
            {30, 10, 60}
        };
        RowSum(arr);
    }
}