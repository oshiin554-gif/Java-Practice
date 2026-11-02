import java.util.Scanner;
public class ResturantMenu {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println(" ---Resturant Menu--- \n 1.Pizza = 200\n 2.Momo = half /- 30 \n 3.Chowmin = half /-  40 \n 4.Burger = 30\n ");
        
        System.out.println("Enter your Choice : ");
         int choice = sc.nextInt();

          System.out.println("Enter the quantity : ");
          int quantity = sc.nextInt();

          int price;
          int Total_bill;

          switch(choice){
            case 1 : System.out.println(" Pizza " );
                      price = 200;
                  Total_bill = price * quantity;
                  System.out.println("You have to pay : " + Total_bill);
                  break;
                  case 2: System.out.println("Momo");
                   price = 30;
                   Total_bill = price * quantity;
                   System.out.println("You have to pay : " +  Total_bill );
                   break;
                   case 3: System.out.println("Chowmin");
                   price = 40;
                   Total_bill = price * quantity;
                   System.out.println("You have to pay : " +  Total_bill );
                   break;
                   case 4: System.out.println("Burger");
                   price = 30;
                   Total_bill = price * quantity;
                   System.out.println("You have to pay : " +  Total_bill );
                   break;
                
          }
          System.out.println("---Thanks for visiting---");
          sc.close();

        }
    
}
