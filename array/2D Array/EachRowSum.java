public class EachRowSum{
    public static void RowSum(int arr[][]){
        int sum = 0;
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                sum += arr[i][j];
            }
            System.out.println("Sum of rows " + i + " after iteration  is : " + sum );
            sum = 0;
        }

    }
    public static void main(String[] args) {
        int arr[][]= {
            {5, 5, 10},
            {20, 20},
            {30, 10, 60}
        };
        RowSum(arr);
    }
}