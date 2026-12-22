  public class AscendingOrder{
   public static void printing(int[] arr){
    
    for(int i = 1; i <arr.length; i++){
        // current value of the element for insertion
       int  currval = arr[i];
       //previous value for comparison
       int j = i-1; 
        // loop for arr to not going out of 0 and comparing previous > currentval 
       while( j>= 0 && arr[j]> currval){
         //moving previoous value to right if currval is smaller
         arr[j+1] = arr[j];
    
        j--;
       }
       //putting the current value at the right place
       arr[j+1] = currval;
    }
    for(int i = 0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
    }
   }
   public static void main(String[] args) {
    int arr[] = { 5, 3, 8, 1, 2};
    printing(arr);
   }
}