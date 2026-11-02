import java.util.Scanner;
public class vowelsconstant {
    public static void main(String[]args){

        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a Character");

        char ch = sc.next().charAt(0);

        ch = Character.toLowerCase(ch);

        if(ch== 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ){
            System.out.println("The character is a vowel");
        }
        else{
            System.out.println("The character is a constant");
        }
       sc.close();
    }
    
}
