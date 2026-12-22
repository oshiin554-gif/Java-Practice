 public class countAndSort{
   public static void countingSort(int [] arr){
     int max = Integer.MIN_VALUE;
     //calculate the max in arr list
     for(int i = 0; i<arr.length; i++){
       max = Math.max( max, arr[i]);
     }
     //counting frequency
      int count[] = new int[max+1];
      for(int i = 0; i<arr.length; i++){
        count[arr[i]]++;
      }
      //rebuilt array
      int index = 0;
      for(int i = 0; i<count.length; i++){
        while(count[i] > 0){
            arr[index] = i;
            index++;
            count[i]--;
        }
      }
      // print an array
      for(int i = 0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
      }
   }
   public static void main(String[] args) {
    int arr[] = {4, 2, 2, 8, 3, 3, 1};
      countingSort(arr);
   }
 }