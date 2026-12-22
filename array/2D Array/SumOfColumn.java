public class SumOfColumn{
    public static void PrintColumnSum(int arr[][]){  
        for(int j = 0; j<arr[0].length; j++){
            int sum = 0;
            for(int i = 0; i<arr.length; i++){
                sum += arr[i][j];
            }
            System.out.println( "sum of column " + j + " is : " + sum);
        } 
    }
    public static void main(String[] args) {
        int arr[][] ={ 
            {5, 10, 15,},
            {20, 25, 30},
            {35, 40, 45}
        };
        PrintColumnSum(arr);
    }
}