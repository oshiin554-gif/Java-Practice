import java.util.*;
public class DisplayMenu {
 public static void main(String args[]){
    Scanner sc = new Scanner (System.in);
    int choice;
    do{
        System.out.println("1.Add");
        System.out.println("2.Subtract");
        System.out.println("3.Exit");
        System.out.println("choose at least one.");
        choice = sc.nextInt();
    }
    while(choice!=3);
    sc.close();
 }   
}
