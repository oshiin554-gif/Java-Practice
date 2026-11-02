import java.util.Scanner;
public class MonthsDays {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year :");
        int year = sc.nextInt();
        System.out.println("Enter the month : ");
        int month = sc.nextInt();
        
     switch (month) {
        case 1,3,5,7,8,10,12 : 
                System.out.println(" This is moth has 31 days. ");
        break;
        case 4,6,9,11 : 
                System.out.println("This month have 30 days.");
        break;
        case 2 : if( year % 400 == 0  ) {
                System.out.println("This month have 29 days.");
                  }
            else{
                System.out.println("This months has 28 days.");
                 }
        break;
        default : System.out.println("Invalid year and month.");
        
        }

        sc.close();
    }    
}
