public class Discount {
    public static void main(String args[]){
        int [] price = { 1000, 500, 300};
        for(int i = 0 ; i < price.length; i++){
            price[i] = price[i] - 10;
            System.out.println(price[i]);
        }
    }
    
}
