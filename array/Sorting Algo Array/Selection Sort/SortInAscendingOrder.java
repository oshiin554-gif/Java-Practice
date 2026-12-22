  public class  SortInAscendingOrder{
    public static void  SelectionSort(int[] arr){
        int n = arr.length;
          for(int i = 0; i<n-1; i++){
            int minIndex = i;
            for(int j = i+1; j<n; j++){
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            //swap
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
    }
    for(int i = 0; i<n; i++){
        System.out.print(arr[i] + " ");
    }
        
    }
    public static void main(String[] args) {
         int arr[] = {5, 2, 4, 9};
         SelectionSort(arr);
    }

   }