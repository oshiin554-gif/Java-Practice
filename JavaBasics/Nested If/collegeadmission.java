import java.util.Scanner;
public class collegeadmission {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age:");
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("show your results for further details");
            System.out.println("Enter the mmarks:");
            int marks = sc.nextInt();
            if(marks>=50){
                System.out.println("you are eligible for admmission");
            }
        }
        else{
            System.out.println("You are not eligible");
        }
        sc.close();
    }    
}
