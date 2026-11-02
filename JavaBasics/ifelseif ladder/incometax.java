import java.util.Scanner;
public class incometax {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the salary");
        int salary = sc. nextInt();
        if(salary <= 300000){
            System.out.println(" NO tax will be paid");
        }
        else if ( salary >= 500000){
            System.out.println("The user must pay tax Rs:" + salary * 5/100);
        }
        else if (salary >= 700000){
            System.out.println("The user must pay tax Rs:" + salary * 10/100);
        }
        else{
            System.out.println("The user must pay tax Rs:" + salary * 20/100);
        }
        sc.close();
    }
    
}
