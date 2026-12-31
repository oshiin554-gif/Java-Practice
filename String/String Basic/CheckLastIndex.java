import java.util.*;
public class CheckLastIndex{
    public static int  LastIndexOf(String Word, char ch){
        
        //creating variable for checking the index in word
        int Last_index = Word.lastIndexOf(ch);

        //checking condition then returning the index value
        if(Last_index >=0){
            return Last_index;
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
        System.out.println("Enter the char to check Last index: ");
        char  ch = sc.next().charAt(0);

        //calling method  and printing 
        System.out.println(LastIndexOf(word, ch));
        sc.close();
    }
}