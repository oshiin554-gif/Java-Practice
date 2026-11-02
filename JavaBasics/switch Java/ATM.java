import java.util.Scanner;
public class ATM {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the Balance : ");
        int balance = sc.nextInt();
        System.out.println(" ----ATM MENU----\n 1.Check Balance\n 2.Deposite Ammount\n 3.Widthrawl Money\n 4.Change Pin\n 5.Exit");
        System.out.println(" Enter your Choice : ");
        int Choice = sc.  nextInt();
        switch (Choice){
            case 1 : System.out.println("Current Balance = " + balance);
            break;
            case 2 :System.out.println("Enter the Deposite Ammount"); 
                    int deposite_ammount = sc.nextInt();
                   balance = deposite_ammount + balance;
                   System.out.println("After Deposite the balance is = " + balance);
                   break;
            case 3: System.out.println("Enter the Widthrawl ammount = " ); 
                   int widthrawl_ammount = sc.nextInt();
                  
                   if(widthrawl_ammount < balance){
                      balance =  balance -  widthrawl_ammount;
                      System.out.println("After Widthrawal the current balance is = " + balance);
                      System.out.println("--- Transaction sucessfull --- ");
                   }
                   else{
                    System.out.println("Insufficient Balance");
                   }
                   break;
           case 4 : System.out.println("--- Change pin ---");
                   System.out.println("Enter the old pin code : " );
                    int old_pin = sc. nextInt();
                    System.out.println("Enter the new pin : ");
                    int new_pin = sc.nextInt();
                    System.out.println("--Sucessfully pin updated--");
                    break;
                    
           case 5 : System.out.println(" Exit ");
                   break;
          
            default : System.out.println(" Invalid Choice ");
                   

        }
        sc.close();
    }    
}
