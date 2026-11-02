public class bitwise {
    public static void main(String[]args){
        int a = 10; 
        //10 = 1010;
        int b = 5;
        //5 = 0101;

        //bitwise &AND (if both bit are 1 then return 1)
        System.out.println("The value of a & b is: " + (a & b));

        // bitwise |OR (if one bit is 1 return 1)
        System.out.println(" The value of a | b is : " + (a | b));

        //bitwise ^XOR (if both are different return 1)
        System.out.println("The value of a ^ b is :" + (a ^ b));

        //bitwise ~not  (flips the bits 1 to 0)
        System.out.println("The value of ~a is : " + (~a));

        /*bitwise left shift << (shift bit to left) 
        if x<<1 then multiple by 2 
        if x<<2 then multiple by 4 
        example x = 5 { 0101}
           y = x<<1 = 10 {1010}
        */
        System.out.println(a<<2);
        // x<<3 then multiple by 8 
        System.out.println(a<<3);

        /*bitwise right shift >>
        it has two term positive and negative
        if no postive then left fill with 0
        if negative left fill with 1 using two's commpliment
        p (x = 16 {00010000}
             y = x>>2 {00000100}
              N ( x = -16 {11110000}
                  y = x>>2 {11111100})
             */
        System.err.println(a>>2);
        System.out.println(b>>2);
        /* unsigned right shift >>> in this left are filled with zero either positive or negative 
       positive ( x = 16 {00010000}
         y = x>>>2 {00000100})

         negative ( x = -16 {11110000}
                y = x>>>2   {00111100 })
        */
        System.out.println(a>>>2);
        System.out.println(b>>>2);
    }

    
}
