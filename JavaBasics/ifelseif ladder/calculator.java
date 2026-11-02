import java.util.*;
public class calculator {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first digit: ");
        int a = sc.nextInt();

        System.out.println("Enter the second digit: ");
        int b = sc.nextInt();

        char operator = sc.next().charAt(0);

        if (operator == '+'){
            System.out.println("The sum of a and b :"+ (a+b));
        }
        else if (operator == '-'){
            System.out.println("The sub of a and b :" + (a-b));
        }
        else if (operator == '*'){
            System.out.println("The mul of a and b :" + (a*b));
        }
        else if (operator == '/'){
            System.out.println("The div of a and b :" + (a/b));
        }
        else if (operator == '%'){
            System.out.println("The modulus of  a and b :" + (a%b));
        }
        else {
            System.out.println("Invalid operator");
        }
        sc.close();
    }
    
}
