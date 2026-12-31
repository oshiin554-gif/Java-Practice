import java.util.*;
public class ISContain{
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);

        //asking user to enter the sentence
        System.out.println("Enter the sentence:");
         String sentence = sc.nextLine();
         
         //user check the word if it exist in the sentence
         System.out.println("Enter the word for checking if it exist in sentence: ");
         String word_Check = sc.next();

         //check if word is exists and print the output is it exists
         if(sentence.contains(word_Check)){
            System.out.println("The word exist in the sentence");
         }else{

            //if word doesn't exists print this 
            System.out.println("Word doesn't exist in the Sentence'");
         }

         sc.close();
    }
}