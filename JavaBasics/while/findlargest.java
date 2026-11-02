import java.util.*;
public class findlargest{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. = ");
        int num = sc.nextInt();
        int i = num;
        int largest = 0;
        while(i > 0 ){
            int digit;
            digit =  i % 10;
            i = i / 10;
            if(digit > largest){
           largest = digit;
        }
        }
        System.out.println("The largest no is = " + largest);
        
        sc.close();
    }
}