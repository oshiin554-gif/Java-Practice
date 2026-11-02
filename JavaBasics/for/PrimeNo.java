import java.util.*;
public class PrimeNo {
    public static void main (String args[]){
    Scanner sc = new Scanner(System.in);
     int n = sc.nextInt();
     boolean isprime = true;
     int count = 0;
      for ( int i = 1; i<=n; i++){
         if( n % i == 0){
         isprime = false;
         count++;
         }
      }
       if(count == 2){
         System.out.println("Number is prime");
       }
       else{
         System.out.println("This is constant no.");
       }
    sc.close();
  }
}
