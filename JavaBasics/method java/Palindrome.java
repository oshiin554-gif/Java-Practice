import java.util.Scanner;
public class Palindrome {
     public static  void palindrome(int num){
     int i= num;
     int reverse = 0;
     while( i > 0){
      reverse = reverse * 10 + i % 10;
         i = i / 10;
     }
     System.out.println(reverse);
     if ( num == reverse){
      System.out.println("This no is palindrome.");
     }
     else{
      System.out.println("This is normla num.");
     }
     }
   public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int palindromereverse;
       palindrome(n);
       
       
          sc.close();
      
    

   }
  
}
