public class sortEven{
   public static void EvenElement(int [] arr){
     
         for(int i = 0; i<arr.length; i++){
             int key = arr[i];
              int j = i-1;
              while(j>=0 && arr[j] < key){
                if(arr[j]% 2 == 0 ){
                arr[j+1] = arr[j];
                j--;
              } }
              arr[j+1] = key;
         } 
         for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
         }
        }
   
    public static void main(String[] args) {
         int arr[] = { 5, 2, 5, 1, 2, 4};
         EvenElement(arr);
    
   }
 }