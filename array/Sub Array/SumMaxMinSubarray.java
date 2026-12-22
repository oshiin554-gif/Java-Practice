public class SumMaxMinSubarray{
    public static void main(String args[]){
         int arr[] = { 2, 4, 6, 8};
         int sum = 0; 
         int maxsum = Integer.MIN_VALUE;
         int minsum = Integer.MAX_VALUE;
         for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                for(int k = i; k <= j; k++){
                    System.out.print( arr[k] + " " );
                    sum = sum + arr[k];
                    if(sum > maxsum){
                        maxsum = sum;
                    }
                    if(sum < minsum){
                        minsum = sum;
                    }
                }
                System.out.println();
                 System.out.println("The sum of sub array is " + sum);
                System.out.println();
                sum = 0;
            }
            System.out.println();
         }
         System.out.println("The min sum of the sub array is = " + minsum);
         System.out.println("The max sum of the sub array is = " + maxsum);
    }
}