import java.util.*;
public class IsStartWith{
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //taking  user input
        System.out.print("Enter any URL : ");
        String link = sc.nextLine();

        //taking input for checking the first word 
        System.out.print("Enter starting word of URL:");
        String prefix = sc.next();

        System.out.println(link.startsWith(prefix));

        sc.close();

     }
}