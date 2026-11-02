import java.util.Scanner;
public class grade{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
       System.out.println("Enter the marks:");
       int marks = sc.nextInt();
       if (marks >=85){
        System.out.println("The student grade is A");
       }
       else if(marks >= 70){
        System.out.println("The student grade is B ");
       }
       else if (marks>=55){
        System.out.println("The student grade is C");
       }
       else if (marks>=45){
        System.out.println("The student grade is D");
       }
       else if ( marks >= 35){
        System.out.println("The student grade is E");
       }
       else{
        System.out.println("Fail");
       }
        sc.close();
    }
}