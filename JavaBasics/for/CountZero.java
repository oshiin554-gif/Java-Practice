import java.util.*;
public class CountZero{
    public static void main(String[]args){
       Scanner sc = new Scanner (System.in);
       System.out.println("Enter the number");
       int num = sc.nextInt();
       int count = 0;
      
        for (int i = num ; i > 0 ; i = i / 10){
          int lastdigit= i % 10 ;
            if(lastdigit == 0 ){
            count++;
            }
          
        }
        System.out.println(count);
        sc.close();
    }
    
}

    

