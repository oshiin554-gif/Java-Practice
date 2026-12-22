public class AllNegative{
    public static void main(String args[]){
       
         int arr[] = { -2, -3, -1, -4};
          int currsum = 0;
           int max = Integer.MIN_VALUE; 
        for(int i = 0; i < arr.length; i++){
            currsum =  currsum + arr[i];
            if(currsum < 0){
               currsum = -1;
            }
            max = Math.max(currsum, max);
        }
        System.out.println("Our max subarray sum is " + max);
    }
}
    