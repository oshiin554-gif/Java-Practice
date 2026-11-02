import java.util.Scanner;
public class ATMLogic {
 public static void main (String[]args){
    Scanner sc = new Scanner (System.in);

      System.out.println("Enter the Acc. Balance = ");

      Double Balance = sc.nextDouble();
       
     System.out.println("Enter the Widthrawl ammount = " );
      Double ammount = sc.nextDouble();
       
      Double remaining_Balance = Balance - ammount ;
     Double current_ammount = Balance - ammount;
    
       if( ammount % 100 == 0){
        if(ammount > Balance){
            System.out.println("Insufficent Balance you can't widthrawl money ");
         }

        if(remaining_Balance >= 500 ){
            System.out.println("Transaction sucessful");}

        else{
            System.out.println("Remainning Balance should be 500");
        } 
    }
    
    else { 
            System.out.println(" widthrawl ammount is Invalid ");
        }
        System.out.println("current Balance after widthrawl " + current_ammount);
        System.out.println( "---Visit Again---"   );


    sc.close();

 }
    
}
