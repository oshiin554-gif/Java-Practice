 import java.util.*;
 public class Method { 
  public static int square(int num){
        return num *num;
     }
      public static String greet(String name){
        System.out.println("Hello" + name);
         return name;
      }
      public static boolean  ISEven(int  num ){
        if (num % 2 == 0){
          return true;
           }
      else{
         return false; }
   }
   public static int factorial(int num){
       int fact = 1;
       num = 10;
       for (int i = 1; i<=num; i++){
        fact = fact * i;
        
      }
      return fact;
   }
   public static int calgrade(int num){
       if (num <= 90){
         System.out.println("A");
       }
       else if( num <= 80){
         System.out.println("B");
       }
       else if( num<= 65){
         System.out.println("C");
       }
       else if( num <= 40){
         System.out.println("D");
       }
       else{
         System.out.println("E");
       }
       return num;
   }
  public static void main (String[] args){
     Scanner sc = new Scanner(System.in);
     int n = 5;
     factorial(n);
       System.out.println(n);
             System.out.println(factorial(n));
         sc.close();
       
    }   
}



