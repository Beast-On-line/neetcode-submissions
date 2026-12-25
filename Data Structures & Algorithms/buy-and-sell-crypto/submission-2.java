class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int best = 0;

        for (int i =0; i < prices.length; i++){
            minPrice = Math.min(minPrice, prices[i]);

            int sale = prices[i] - minPrice;

            best = Math.max(sale, best);
        }

        return best;
    }
}
