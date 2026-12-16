class Solution {
    
    int[] map = new int[46];

    public int climbStairs(int n) {
        if (n <= 1)
            return 1;

        var a = map[n - 1] > 0 ? map[n - 1] : climbStairs(n - 1);
        var b = map[n - 2] > 0 ? map[n - 2] : climbStairs(n - 2);

        var sum = a + b;
        map[n] = sum;

        return sum;
    }
}
