import java.util.Scanner;
public class weekdays {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter the day of the week ");
        String day = sc.nextLine();

        if(day.equalsIgnoreCase("monday")){
            System.out.println("It's Monday, 1st day of week");
        }
        else if (day.equalsIgnoreCase("tuesday")){
            System.out.println("It's Tuesday, 2nd day of week");
        }
        else if (day.equalsIgnoreCase("wednesday")){
            System.out.println("It's Wednesday, 3rd day of week");
        }
        else if (day.equalsIgnoreCase("thursday")){
            System.out.println("It's Thursday, 4th day of week");
        }
        else if (day.equalsIgnoreCase("friday")){
            System.out.println("It's Friday, 5th day of week");
        }
        else if (day.equalsIgnoreCase("saturday")){
            System.out.println("It's Saturday, 6th day of week");
        }
        else if (day.equalsIgnoreCase("sunday")){
            System.out.println("It's Sunday, 7th day of week");
        }
        else{
            System.out.println("Invalid entry, enter a valid day");
        }
        sc.close();
    } 
}
