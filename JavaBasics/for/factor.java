import java.util.Scanner;
public class factor{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no for factor:");
         int n = sc.nextInt();
           int count = 0 ;
         for(int i=1; i <= n ; i++){
            if ( n % i == 0){

                System.out.println("factors are : " + i);
               count++;
           }  
         }
         System.out.println("Total factors are: " + count);
        sc.close();

    }
}