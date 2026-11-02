import java.util.*;
public class rolebaseaccess {
    public static void  main(String[]args){

        Scanner sc = new Scanner (System.in);

        System.out.println("Enter your role:");
       String role  = sc.nextLine();

       if (role.equalsIgnoreCase("admin")){
        System.out.println("you have full access");
       }
       else if (role.equalsIgnoreCase("user")){
        System.out.println("Limited access");
       }
       else if (role.equalsIgnoreCase("guest")){
        System.out.println("View only");
       }
       else {
        System.out.println("Invalid role");
       }
       sc.close();
    }
    
}
