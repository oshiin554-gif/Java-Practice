import java.util.*;
public class palindromereverse {
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter the no. = ");
         int num = sc.nextInt();
         int i = num;
         int reverse = 0;
         while(i>0){
            reverse =reverse * 10 + i % 10;
            i= i/10;
    
         }
         System.out.println(reverse);
         if(num  == reverse ){
                System.out.println(" No. is palindrome");
            }
            else{
                System.out.println(" This is a normal no.");
            }

        sc.close();
    }
}
