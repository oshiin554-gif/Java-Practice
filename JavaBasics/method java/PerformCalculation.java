public class PerformCalculation {
   public  static void EvenOdd(int number){
        if(number % 2 == 0){
            System.out.println("This no. is even.");
        }
        else{
            System.out.println("This no. is odd.");
        }   
    }
      public static int sum(int a, int b){
        return a + b;
      }
      public static int multiply( int a , int b){
        return a * b;
      }
    public static void main (String args []){
           EvenOdd(6);
           System.out.println(sum( 5 , 10));
           System.out.println(multiply( 5 , 5));
    }
    
}
