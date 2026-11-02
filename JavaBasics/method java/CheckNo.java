import java.util.*;
public class CheckNo {
   static void  findlargest(Scanner sc){
    
           System.out.println(" ---Checking the Largest--- " );
           System.out.println("Enter the first no. = ");
        int num1 = sc.nextInt();
        System.out.println("Enter the second no. = ");
        int num2 = sc.nextInt();
        if(num1 > num2){
            System.out.println("The num1 is largest");
        }
        else{
            System.out.println("Num2 is largest");
      
    }}
     static void Evenodd(Scanner sc){
      System.out.println("---Checking EVEN & ODD---");
        System.out.println("Enter the no = ");
         int a = sc.nextInt();
         if( a % 2 == 0 ){
            System.out.println("This no. is even");
         }
         else{
            System.out.println("This is odd");
         }
     }

     static void Checkgrade(Scanner sc){
       System.out.println("---Checking Grade---");
        System.out.println("Enter the marks = ");
        int marks = sc.nextInt();
          if( marks >= 90){
            System.out.println("Grade A");
          }
          else if( marks >= 75){
            System.out.println("Grade B");
          }
          else if (marks >= 65){
            System.out.println("Grade C");
          }
          else if (marks >= 45){
            System.out.println("Grade D");
          }
          else {
            System.out.println("Fail");
          }
        sc.close();

     }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        findlargest( sc);
        Evenodd( sc);
        Checkgrade( sc); 
        sc.close(); 
    }
    
}
