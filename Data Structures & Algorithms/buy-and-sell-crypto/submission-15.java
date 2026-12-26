class Solution {
    public int maxProfit(int[] prices) {
        int i = 0;
        int j = i + 1;
        int max = 0;
        while (j < prices.length) {
            var profit = prices[j] - prices[i];
            max = Math.max(max, profit);

            if (prices[i] > prices[j]) {
                i++;
            } else {
                j++;
            }
        }
        return max;
    }
}
