public class LargestIndex{
public static void main(String[] args) {
       int arr [] = { 15, 7, 22, 9, 31,18}; 
         int largest = Integer.MIN_VALUE;
         int index = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest){
               largest = arr[i]; 
               index = i;
            }
        }
          System.out.println("Largest value form arr is = " + largest);
          System.out.println(" Index value of the larget num is = " + index );
    }
}