class Solution {
    public int maxProfit(int[] prices) {
        int i = 0;

        int max = 0;
        int j = i + 1;
        while (j < prices.length) {
            max = Math.max(max, prices[j] - prices[i]);
            if (prices[i] > prices[j]) {
                i++;
            } else {
                j++;
            }
        }
        return max;
    }
}
