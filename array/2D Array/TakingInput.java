 import java.util.*;
 public class TakingInput{
 public static void main(String[] args) {
     //using Scanner classs
      Scanner sc = new Scanner(System.in);

      //initailizig array row and column
    int arr[][] = new int[2][3];

    System.out.println("Enter the array elements : ");

    //taking input from user
      for(int i = 0; i<arr.length; i++){
        for(int j = 0; j<arr[i].length; j++){
            //taking elements
             arr[i][j] = sc.nextInt();
        }
      }
   //printing 2D array element
    System.out.println("Print 2D array : "); 
      for(int i = 0; i<arr.length; i++){
        for(int j = 0; j<arr[i].length; j++){

          System.out.print(arr[i][j] + " ");
        }
          System.out.println();
      }   
    sc.close();
 }
 }