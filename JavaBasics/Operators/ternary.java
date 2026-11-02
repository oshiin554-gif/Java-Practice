import java. util.Scanner;
public class ternary {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age:");
        int age;
        age = sc.nextInt();
        // Ternary operator 
        String result = (age >= 18) ? "adult" : "minor";
        System.out.println(result);

        sc.close();
    }
    
}
