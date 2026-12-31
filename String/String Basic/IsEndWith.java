import java.util.*;
public class IsEndWith{
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //taking  user input
        System.out.print("Enter any File name of programming: ");
        String file_Name = sc.nextLine();

        //taking input for checking the first word 
        System.out.print("Enter the exteension of file:");
        String extension = sc.next();

        System.out.println(file_Name.endsWith(extension));

        sc.close();

     }
}