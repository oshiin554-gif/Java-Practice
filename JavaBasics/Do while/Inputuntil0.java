import java.util.*;
public class Inputuntil0 {
    public static void main(String args[] ){
        Scanner sc = new Scanner(System.in);
        int num;
        do{
            System.out.println("Enter the num");
             num = sc.nextInt();
        }
        while(num!=0);
        sc.close();
    }
}
