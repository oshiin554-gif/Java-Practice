public class evenno {
    public static void main(String[] args) {
         int[] No = { 2, 3, 5, 6, 8, 10, 13, 12};
         for( int number : No){
             if(number % 2 == 0){
                System.out.println(number);
             }
         }
    }
}
