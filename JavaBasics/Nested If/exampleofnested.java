import java.util.*;
public class exampleofnested {
    public static void main(String[]args){

        Scanner sc = new Scanner (System.in);

        System.out.print("Enter your age:");
         int age = sc.nextInt();

         if (age >= 18){
            System.out.println("You can enter the club");
              if (age <= 18){
                System.out.println(("show your Id card for proof to enter "));
              }
         }
         else {
            System.out.println(" you are minor you cannot enter  :");
         }
          sc.close();
    }
    
    
}
