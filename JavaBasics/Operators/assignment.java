public class assignment {
  public static void main (String[]args){
      // simple assignment op
    int  a = 10;
    System.out.println(a); // 10

    //add & assign 
      a=10;
      a += 5;
      System.out.println( " add +5 : " + a);
       
      // sub & assign 

      a -= 10;
      System.out.println("sub -10 :" + a);

      //mul & assign 
       a *= 6;
       System.out.println("mul *6: " + a);

       // div & assign 
        a /= 2;
        System.out.println(" div /2 :" + a);

        // mod & assign 
        a %= 7;
        System.out.println(" mod %7: " + a);

        //bitwise & assign
        //a = 1 (0001) 
         a &= 3; //(0011) = 0001
        System.out.println("bitwise & assign : " + a);

        //bitwise | assign
        a |=4; // 0001 | 0100 = 0101
        System.out.println("bitwise | assign : " + a);
        
        //bitwise ^ assign
        a ^= 2; // 0101 ^ 0010 = 0111
        System.out.println("bitwise ^ assign : " + a);

        //bitwise << assign
        a <<= 1; // 0111 << 1 = 1110
        System.out.println("bitwise << assign : " + a);
         
        //bitwise >> assign
        a >>= 2; // 1110 >> 2 = 0011
        System.out.println("bitwise >> assign : " + a);

        //bitwise >>> assign
        a >>>= 1; // 0011 >>> 1 = 0001
        System.out.println("bitwise >>> assign : " + a);
  } 
}
