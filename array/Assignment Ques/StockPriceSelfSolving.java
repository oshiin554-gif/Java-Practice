public class StockPriceSelfSolving {
   public static void main(String[] args) {

      int price[] = { 7, 6, 4, 3, 1 };

      // Stores the minimum buying price found so far
      int buyprice = Integer.MAX_VALUE;

      // Stores the maximum profit
      int maxprofit = 0;

      for (int i = 0; i < price.length; i++) {

         // Check if the current price is greater than the buying price
         if (buyprice < price[i]) {

            // Calculate profit by selling at the current price
            int profit = price[i] - buyprice;

            // Update maximum profit if the current profit is greater
            maxprofit = Math.max(profit, maxprofit);

         } else {

            // Update buying price if a smaller price is found
            buyprice = price[i];
         }
      }
      System.out.println(maxprofit);
   }
}