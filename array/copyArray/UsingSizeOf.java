  import java .util.*;
  public class UsingSizeOf{
     public static void main(String[] args) {
         int arr[] = {10, 20, 30, 40};
          int copy[] = Arrays.copyOf(arr, 6);
          copy[4] = 50;
          copy[5] = 60;
          System.err.println("Original" +Arrays.toString(arr) );
          System.err.println("Copy arr" + Arrays.toString(copy));
     }
 }