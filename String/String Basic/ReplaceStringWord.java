import java.util.*;
public class ReplaceStringWord{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Taking user input 
        System.out.println("Enter the word : ");
        String word = sc.next();

        //taking input for replacing letters
        System.out.println("Enter the char to replace form word:  ");
        char  old_ch = sc.next().charAt(0);

        //taking for adding new char to the word 
        System.out.println("enter the new ch u want to enter in word : ");
        char new_ch =  sc.next().charAt(0);

        //printing the updated output after replacing letters
        System.out.println(word.replace(old_ch, new_ch));
    }
}
