import java.util.*;
public class InputConcat{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //taking user input for joining them together 
        System.out.print("Enter the Strings : ");
        String str1 = sc.next();
        String str2 = sc.next();
        String str3 = sc.next();

        //applying concat method for combining the strings  
        String result = str1.concat(str2.concat(str3));
        System.out.println(result);

        sc.close();
    }
}