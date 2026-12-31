import java.util.*;
public class toCharArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //taking user input 
        System.out.println("Enter the word to convert into CharArray");
        String str = sc.next();

        //converting string into CharArray
        char [] arr = str.toCharArray();

        //traversing the array and printing the even indexes
        for(int i = 0; i<arr.length; i++){
            if(i % 2 == 0){
                System.out.println(arr[i]);
            }
        }
        sc.close();
    }
}