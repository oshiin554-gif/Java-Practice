public class butterfly {
    public static void main(String args []){
        for (int i = 1; i<= 5; i++){
            for (int j = 1 ; j<= i; j++){
                System.out.print("*");
            }
            for(int a = 8 ; a >=2*i-1; a--){
                System.out.print(" ");
            }
            for( int x = 1; x <= i; x++){
                System.out.print("*");
            }
            System.out.println();
        }
        for ( int i=1; i<=5; i++){
            for( int j=4;j>=i; j--){
                System.out.print("*");
            }
            for(int a = 0; a<=2*i-1; a++){
                System.out.print(" ");
            }
            for(int x = 4; x>=i; x--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
