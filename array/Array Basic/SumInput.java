import java.util.*;
public class SumInput{
    public static void main(String args[]){
      Scanner sc = new Scanner (System.in);
       int [] num = new int [2];
       int sum = 0;
       for(int i = 0; i < num.length; i++){
        num[i] = sc.nextInt();
       }
       for ( int i = 0; i < num.length; i++){
        sum = sum + num[i];
       }
       System.out.println( " Sum of array num is = " + sum);
      sc.close();
    }
}