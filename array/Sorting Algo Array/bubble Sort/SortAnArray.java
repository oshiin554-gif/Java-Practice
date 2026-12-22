public class SortAnArray{
    public static void main(String[] args) {
        int arr [] = {7, 4, 9, 2};
         for(int i = 0; i<arr.length-1; i++){
            for(int j = 0; j<arr.length-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int swap = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = swap;
                }
            }
         }
         for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
         }
    }
}