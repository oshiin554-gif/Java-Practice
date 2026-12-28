public class Discount {
    public static void main(String args[]){

        // declaring array 
        int [] price = { 1000, 500, 300};

        //traverse through array 
        for(int i = 0 ; i < price.length; i++){

            //calculate  discount and print 
            price[i] = price[i] - 10;
            System.out.println(price[i]);
        }
    }
    
}
