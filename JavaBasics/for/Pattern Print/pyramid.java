public class pyramid {
    public static void main(String ags[]){
        for(int i = 1; i <= 5; i++){
            for(int  a = 5; a>i; a--){
                System.out.print( " ");
            }
            for(int j = 1; j <= 2*i-1 ; j++){
                   System.out.print( "*");
            }
            System.out.println();
        }
    }
    
}
