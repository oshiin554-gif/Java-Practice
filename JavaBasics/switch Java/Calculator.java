import java.util.Scanner;
public class Calculator{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = 10;
        int b = 20;

        System.out.println("Enter the char :");
        char op = sc.next().charAt(0);     
          
          switch (op){
            case '+': 
            System.out.println("Addition : " + (a+b));
            break;
            case '-': 
            System.out.println("Subtraction : " + (a-b));
            break;
            case '*': 
            System.out.println("Multipe : " + (a*b));
            break;
            case '/': 
            System.out.println("Division : " + (a/b));
            break;
            case '%': 
            System.out.println("Module : " + (a%b));
            break;
            default:
            System.out.println("Invalid op");
          }
          sc.close();
        
    }
}