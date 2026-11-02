import java.util.Scanner;
public class salarybonus {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the salary:");
        int salary = sc.nextInt();
        if(salary >= 50000 ){
            System.out.println( "10 percent bonus =" + salary * 10/100);
        }
        else{
        System.out.println("5 percent bonus =" + salary * 5/100);
        }
        sc.close();
    }
    
}
