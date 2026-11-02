import java.util.*;
public class password {
   public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
     String password = "Oshin0554@";
     String pswrd;
     do{
        System.out.println("Enter the password: ");
        pswrd = sc.nextLine();
     } 
     while(!pswrd.equals(password));

    sc.close();

   } 
}
