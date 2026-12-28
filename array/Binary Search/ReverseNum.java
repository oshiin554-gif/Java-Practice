public class ReverseNum{
    public static void main(String args[]){
         int arr[] = { 10, 20, 30, 40};

         // Initialize two pointers
         int left = 0;
         int right = arr.length - 1;

         // Reverse the array using two pointers
         while(left < right){

             // Swap the left and right elements
             int temp = arr[left];
             arr[left] = arr[right];
             arr[right] = temp;

             // Move pointers towards the center
             left++;
             right--;
         }

         // Print the reversed array
         for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
         }
    }
}