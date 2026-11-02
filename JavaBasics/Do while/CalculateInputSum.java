import java.util.*;
public class CalculateInputSum {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
       int  sum = 0;
        int num;
        do{
            System.out.println("Enter the number = ");
            num = sc.nextInt();
            sum = sum + num;
            }
            while(num!=0);
        System.out.println(sum);
    
      sc.close();

    }
    
}
