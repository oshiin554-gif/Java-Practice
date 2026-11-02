import java.util.*;
public class countsamedigit {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. = ");
        int num = sc.nextInt();
        int i = num;
       int count = 0;
        while(i > 0 ){
            int digit;
            digit =  i % 10;
            i = i / 10;
            if(digit == 5){
           count++;
        }
        }
        System.out.println(count);
        
        sc.close();
    }
}
    

