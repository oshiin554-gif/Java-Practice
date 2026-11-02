import java.util.*;
public class countdigit{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. = ");
        int num = sc.nextInt();
        int count = 0;
        int i = num;
        while( i > 0){
            count++;
            i = i / 10;
        }
        System.out.println(count);

        sc.close();   
    }
}