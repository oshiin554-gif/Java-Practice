import java.util.*;
public class CountEven {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int num;
        do{
            System.out.println("Enter the num = ");
            num = sc.nextInt();
            if( num % 2 == 0){
                count++;
            }

        }
        while(num != -1);
        System.out.println(count);
        sc.close();
    }
    
}
