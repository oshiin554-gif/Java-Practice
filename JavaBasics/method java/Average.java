public class Average {
    public static int  average(int a, int b, int c){
         int sum = a + b + c;
       int average = sum / 3;
           return average;
   }
   public static void main(String args[]){
       int a =  5 ;
       int b = 3;
       int c= 10;
       int avg = average( a, b, c);

       System.out.println(avg);
    

   }
}
