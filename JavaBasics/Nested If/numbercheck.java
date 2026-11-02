import java.util.*;
public class numbercheck{
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");

        int num = sc.nextInt();
        if(num>0){
            System.out.println("The number is positive");
            if(num % 2 ==0){
                System.out.println("The number is positive & even");
            } else{
                System.out.println("The number is positive & odd");
            }
            }
            else {
                System.out.println("The number is negative");
            }
            sc.close();
        }
        
    }
