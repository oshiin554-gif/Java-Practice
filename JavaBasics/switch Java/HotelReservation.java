import java.util.Scanner;
public class HotelReservation {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println(" ----Hotel Reservation----\n 1.Single Room - Rs 15,000/ day\n 2.Double Room -Rs 2,500 / day\n 3. Deluxe room - Rs 4,000 /day \n 4.Suite - Rs 7,000 /day \n");
        System.out.println("Enter the Room choice : ");
        int choice = sc.nextInt();
        System.out.println("Enter the no. of days : ");
        int days = sc.nextInt();
        int Total_bill = 0  ;
        int price;
         switch(choice){
            case 1: System.out.println("Single Room ");
                  price = 15000;
                  Total_bill = price * days;
                  System.out.println(" you have to pay = " +  Total_bill);
                  break;
           case 2: System.out.println("Doublele Room ");
                  price = 2500;
                  Total_bill = price * days;
                  System.out.println(" you have to pay = " +  Total_bill);
                  break;
           case 3: System.out.println("Deluxe Room ");
                  price = 4000;
                  Total_bill = price * days;
                  System.out.println(" you have to pay = " +  Total_bill);
                  break;
           case 4: System.out.println("Suite Room ");
                  price = 4000;
                  Total_bill = price * days;
                  System.out.println(" you have to pay = " +  Total_bill);
                  break;
           default : System.out.println("Enter the valid choice");
           break;
         }
            System.out.println("---Select The Payment method --- \n 1.Cash\n 2.Card \n 3. UPI \n");
           int  payment = sc.nextInt();
           switch(payment){
            case 1: System.out.println("pay through cash: " + Total_bill);
              break;
            case 2: System.out.println("Pay with Card : " + Total_bill);
            break;
            case 3 : System.out.println("Pay with UPI :" + Total_bill);
            break;
                   
            default: System.out.println("Enter the valid Payment details");

           }
           System.out.println("--Enjoy your Vacations-- ");

   sc.close();
    
    }
}
