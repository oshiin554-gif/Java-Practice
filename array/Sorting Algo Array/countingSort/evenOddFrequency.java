  import java.util.Arrays;
  public class evenOddFrequency{
     public static void PrintEvenOdd(int [] arr ){
      int max = 0;
      for(int i = 0; i<arr.length; i++){
        max = Math.max(max, arr[i]);
      }
      int countEven = 0;
      int countOdd = 0;
       int count [] = new int [max+1];
       for(int i = 0; i<arr.length; i++){
        count[arr[i]]++;
        if(arr[i] % 2 == 0){
          countEven++;
        }
        else{
            countOdd++;
        }
       }
        int index = 0;
        for(int i = 0;i<count.length; i++){
            while(count[i] > 0){
              arr[index] = i ;
              index++;
              count[i]--; 
            } 
        } 
        System.out.println(" Counts Of Total Even num  include duplicate are = " + countEven);
        System.out.println(" Counts of Total Odd num including duplicates are = " + countOdd);
     }
     
       
 public static void main(String[] args) {
    int arr[] = {2, 4, 3, 2, 5, 4, 6, 3, 2};
      PrintEvenOdd(arr);
     System.out.println(Arrays.toString(arr));
 }
 }