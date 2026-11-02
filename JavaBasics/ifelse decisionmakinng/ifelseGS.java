import java.util.Scanner;
 public class ifelseGS{
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a num 1 :");
        int num1 = sc.nextInt();
        System.out.println("Enter a num 2: ");
        int num2 = sc. nextInt();
         if (num1>num2){
            System.out.println( " num1 is greater");
         }
         else{
            System.out.println("num2 is greater");
         }
         sc.close();
    }
 }