public class FindMaximum {
    public static void main (String args[]){
        int [] Product_Price = { 300, 500, 100, 1000, 250,};
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < Product_Price.length; i++){
            if( Product_Price[i] > max){
                max = Product_Price[i];
            }
        }
        System.out.println(max);
    }
    
}
