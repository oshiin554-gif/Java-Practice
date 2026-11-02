import java.util.*;
public class FindLargest {
    static void CheckLargest(int a, int b, int c){
      if( a > b && a > c  ){
        System.out.println(" A is Largest");
      } 
      else if (b > a && b > c){
        System.out.println(" B is Largest");
      }
      else{
        System.out.println(" C is Largest.");
      }
    }
   public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first no.");
    int a = sc.nextInt();
    System.out.println("Enter the Second no.");
    int b = sc.nextInt();
    System.out.println("Enter the third no.");
    int c = sc.nextInt();
     CheckLargest( a, b, c);
    sc.close();
   }
    
}
