import java.util.*;
public class Searchuser {
    public static void UserId(int userid){
      System.out.println(userid);
    }
    public static void UserName( String username){
     System.out.println(username);
    }
    public static void main(String args []){
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter id & name for login.");
   System.out.println("Enter UserName : ");
      String uname = sc.nextLine();
   System.out.println("Enter Id :  ");
      int id = sc.nextInt();
      
      UserId(id);
      UserName(uname);
       sc.close();
    }
    
}
