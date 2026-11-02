import java.util.Scanner;
public class arithematicOP {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
         int a = sc.nextInt();
         int b = sc.nextInt();

         int sum = a+b;
         int sub = a-b;
         int mul = a*b;
         int div = a/b;
         int mod = a%b;

         System.out.println("the sum of a and b is :" + sum);
         System.out.println("the sub of a and b is :" + sub);
         System.out.println("the mul of a and b is :" + mul);
         System.out.println("the div of a and b is : " + div);
         System.out.println("the mod of and b is :" + mod );

         sc.close();
    }

    
}



