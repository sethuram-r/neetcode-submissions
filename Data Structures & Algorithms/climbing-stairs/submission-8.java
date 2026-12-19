class Solution {
    public int climbStairs(int n) {
        int sum = 0;
        int prev1 = 1;
        int prev2 = 1;
        for (int i = 2; i <= n; i++) {
            sum = prev1 + prev2;
            prev1 = prev2;
            prev2 = sum;
        }
        return (n == 1) ? prev2 : sum;
    }
}
