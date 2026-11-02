import java.util.*;
 public class positivenegative{
    public static void main(String[]args){
         
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter a number:");
         int num = sc.nextInt();
            if ( num >= 0){
                System.out.println("The number is positive");
                if(num == 0){
                    System.out.println("The number is zero");
                }
                
            }
            else if (num < 0){
                System.out.println("The number is negative");
            }
            else{
                System.out.println("This is not a number");
            }
            sc.close();
    }
 }
