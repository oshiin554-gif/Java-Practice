import java.util.Scanner;
public class input {
    public static void main (String[]args){

        Scanner sc = new Scanner(System.in);

        // taking bool input form user
        boolean myBoolean = sc.nextBoolean();
         
        //taking byte input
        byte myByte = sc.nextByte();

        //taking short input
        short myShort = sc.nextShort();

        //taking int
        int myInt = sc.nextInt();
        
        //taking long
        long myLong = sc.nextLong();

        //taking float 
        float myFloat = sc.nextFloat();

        //taking double 
        double myDoouble = sc.nextDouble();

         sc.nextLine();
        //taking string 
        String myString = sc.nextLine();
        //taking char
        char mychar = sc.next().charAt(0);

        System.out.println(myBoolean);
       System.out.println(myByte);
       System.out.println(myShort);
       System.out.println(myInt);
       System.out.println(myLong);
       System.out.println(myFloat);
       System.out.println(myDoouble);
       System.out.println(myString);
       System.out.println(mychar);

       sc.close();
    }
    
}
