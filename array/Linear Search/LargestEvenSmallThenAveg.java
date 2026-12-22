public class LargestEvenSmallThenAveg{
public static void main(String[] args) {
       int arr [] = { 5, 18, 7, 24, 12, 9, 30, 16, 3, 22}; 
         int largest = Integer.MIN_VALUE;
         int index = Integer.MIN_VALUE;
         int  sum = 0;
        for(int i = 0; i < arr.length; i++){
             sum = sum + arr[i];
        }
        int average = sum / 10;
        System.out.println("The average of the array list is = " + average);
        for(int i = 0; i < arr.length; i++){
            if ( arr[i] % 2 == 0){
                if(arr[i] < average){
                  largest = arr[i];
                    index = i;
                }
                
            }
        }
          System.out.println("Largest value form arr is = " + largest);
          System.out.println(" Index value of the larget num is = " + index );
    }
}