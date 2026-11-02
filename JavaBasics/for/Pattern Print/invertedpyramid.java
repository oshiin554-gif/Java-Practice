public class invertedpyramid {
    public static void main(String args[]){
        for( int i = 1 ; i<= 5; i++){
            for ( int a = 0;  a < i ; a++){
                System.out.print(" ");
            }
            for(int j = 9 ; j >= 2*i-1; j-- ){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
