public class CountPairs{
    public static void main(String args[]){
      int arr[] = { 2, 5, 7, 9};
      int n = arr.length;
         int CountPair = (int) n * ( n - 1 )/2;
        System.out.println("Total pairs fount from the aray list are = " + CountPair); 
    }
}