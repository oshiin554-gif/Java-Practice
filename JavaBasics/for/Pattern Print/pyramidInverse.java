public class pyramidInverse {
    public static void main(String args []){
        for( int i = 1; i <= 6; i++){
            for( int a = 1; a < i ; a++ ){
                System.out.print(" ");
            }
            for (int j = 11; j >= 2*i-1; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
