public class SellBuyStock {
    public static void main(String[] args) {
        int price[] = { 7, 1, 5, 3, 6, 4 };

        int buyprice = Integer.MAX_VALUE;
        int maxprofit = 0;

        for (int i = 0; i < price.length; i++) {

            // Check if the current price is higher than the buy price
            if (buyprice < price[i]) {

                // Calculate profit and update maximum profit
                int profit = price[i] - buyprice;
                maxprofit = Math.max(maxprofit, profit);

            } else {
                // Update buy price if we find a lower price
                buyprice = price[i];
            }
        }

        System.out.println(maxprofit);
    }
}