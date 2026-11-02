public class BinaryToDecimal {
  public static void bintodec(int num){
    int mynum = num;      
    int power = 0;
           int decnum = 0;
            while( num > 0){
             int  last_digit = num % 10;
              decnum = decnum +( last_digit * (int)Math.pow (2, power));
             
              power++;
              num = num / 10;
            }
            System.out.println("Decimal of " + mynum + " = " + decnum);
   }
   public static void main(String args[]){
      bintodec(111);

   }  
}
