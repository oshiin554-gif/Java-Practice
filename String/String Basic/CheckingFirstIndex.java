import java.util.*;
public class CheckingFirstIndex{
    public static int  IndexOf(String Word, char ch){
        
        //creating variable for checking the index in word
        int index = Word.indexOf(ch);

        //checking condition then returning the index value
        if(index >=0){
            return index;
        }else{

            // if the char is not exits return -1
            return -1;
        }

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //taking user input for the word
        System.out.println("Enter the word :");
        String word = sc.next();

        //taking the char input
        System.out.println("Enter the char to check: ");
        char  ch = sc.next().charAt(0);

        //calling method  and printing 
        System.out.println(IndexOf(word, ch));
        sc.close();
    }
}