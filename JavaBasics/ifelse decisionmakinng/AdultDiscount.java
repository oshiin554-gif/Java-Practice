import java.util.Scanner;
public class AdultDiscount {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age:");
        int age = sc. nextInt();
        if(age >= 60){
            System.out.println("Thea senior citizen discount is approved");
        }
        else{
            System.out.println("Not and adult no discount available");
        }
        sc.close();
    }
    
}
