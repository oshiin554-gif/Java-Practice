import java.util.Scanner;
public class primitive {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        byte b = sc.nextByte();
        short s = sc.nextShort();
        int i = sc.nextInt();
        long l = sc.nextLong();
        float f = sc.nextFloat();
        double d = sc.nextDouble();
        char c = sc.next().charAt(0);
        sc.nextLine();
        
        boolean bool = sc.nextBoolean();
      
        // printing the values 
        System.out.println("byte age: " + b );
        System.out.println("short roll no:" + s);
        System.out.println("int marks:" + i);
        System.out.println("long phone no:" + l);
        System.out.println("float sgpa:" + f);
        System.out.println("double fees per sem:" + d);
        System.out.println("first letter of name :" + c);
        System.out.println(" is student passed?" + bool);

        sc.close();
    }

}



