import java.util.*;
public class movie {
    public static void main(String[]args){

        Scanner sc = new Scanner (System.in);
         System.out.println("Enter your age:");
         int age = sc.nextInt();
         boolean hasticket = true;

         if (age >= 21){
            if(hasticket){
                System.out.println("enjoy the movie");
            }
            else{
           System.out.println(" buy ticket first ");}
           }
           else{
            System.out.println("you can't  watch the movie");
           }
           sc.close();
         }
         
        }

