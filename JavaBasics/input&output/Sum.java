import java.util.Scanner;
public class Sum {
    public static void main(String[]args){

        Scanner sc = new Scanner (System.in);

        int num = sc.nextInt();
        System.out.println("Enter num1: " + num);
         int num2 = sc.nextInt();
         System.out.println("Enter num2: " + num2);
         int sum = num + num2; 

         System.out.println("sum of two num:" + sum);
         sc.close();
    }
    
}
