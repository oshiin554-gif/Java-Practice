import java.util.*;
public class checkchtype {
    public static void main(String[]args){
         
        Scanner sc = new Scanner (System.in);
       System.out.println("Enter the charracter:");

        char ch = sc.next().charAt(0);
        ch = Character.toLowerCase(ch);
         if (ch >= 'a' && ch<= 'z'){
            System.out.println("The character is a alphabet");
         }
         else if (ch>= '0' && ch<= '9'){
            System.out.println("The character is a digit");
         }
         else {
            System.out.println("The character is a symbol");
         }
         sc.close();
    }
}
