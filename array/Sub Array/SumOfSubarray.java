 public class SumOfSubarray{
    public static void main(String[] args) {
        int arr [] = { 2, 4, 6, 1};
        int sum = 0; 
         for ( int i = 0; i<arr.length; i++){
            for(int j = i; j<arr.length; j++){
                for(int k = i; k <= j; k++){
                    System.out.print( arr[k] + " ");
                    sum = sum + arr[k];
                }
                System.out.println();
                System.out.println(sum);
                System.out.println();
                sum = 0;
            }
            System.out.println();

         }
    }
 }
