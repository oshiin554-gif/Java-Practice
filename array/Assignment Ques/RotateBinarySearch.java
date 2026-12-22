public class RotateBinarySearch{
public static void main(String[] args) {
  int arr[] = {4, 5, 6, 7, 0, 1, 2};  
  int target= 0;
   int left = 0;
   int right = arr.length - 1;
   while(left <= right){
      int mid = (left + right) /2;
      mid = mid + 1;
      if(arr[mid] == target){
        System.out.println("The target was found at the index = " + mid );
        break;
      } else if(arr[mid] < target){
        left = mid + 1;
      }else{
        right = mid -1;
      }
   }
}
}