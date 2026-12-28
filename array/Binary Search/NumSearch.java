public class NumSearch{
    public static void main(String args[]){
         int arr[] = { 10, 20, 30, 40, 50, 60};
         int target = 40;

         // Initialize the starting and ending indexes
         int left = 0;
         int right = arr.length - 1;

         // Repeat until the search range becomes empty
         while( left <= right){

            // Find the middle index
            int mid = (left + right) / 2;

            // Check if the middle element matches the target
            if( arr[mid] == target){
                  System.out.println("Array found at index = " + mid);
                  break;

            // If the middle element is smaller, search the right half
            }else if ( arr[mid] < target){
                left = mid + 1;

            // If the middle element is greater, search the left half
            }else{
                right = mid - 1;
              }
            }
    }
}