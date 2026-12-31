import java.util.*;
public class TrimmingString{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);


        //Enter the sentence for trimming 
        System.out.println("Enter the Sentence : ");
        String sentence = sc.nextLine();

        //updated output 
        System.out.println("After Trimming : " + sentence.trim());

        sc.close();
    }
}