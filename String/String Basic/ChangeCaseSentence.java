import java.util.*;
public class ChangeCaseSentence{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //taking user input
        System.out.println("Enter the sentence:");
        String sentence = sc.nextLine();

        //convert sentence to uppercase 
         System.out.println(sentence.toUpperCase());

         //convert the same sentence to lowercase
         System.out.println(sentence.toLowerCase());

        sc.close();
    }
}