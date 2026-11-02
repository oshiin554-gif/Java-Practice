import java.util.Scanner;
public class divisible {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
         System.out.println("enter a num:");
         int num = sc.nextInt();
         System.out.println("enter a num2:");
         int num2 = sc.nextInt();

         if (num % num2 == 0){
            System.out.println("num is divible by num2");
         }
         else{
            System.out.println("num is not not divible");
         }
      sc.close();
    }
    
}
