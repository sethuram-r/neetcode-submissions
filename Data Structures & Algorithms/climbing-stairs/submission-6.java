class Solution {
    Map<Integer, Integer> map = new HashMap<>();
    public int climbStairs(int n) {
        if (n <= 1)
            return 1;

        var a = !map.containsKey(n - 1) ? climbStairs(n - 1) : map.get(n - 1);
        var b = !map.containsKey(n - 2) ? climbStairs(n - 2) : map.get(n - 2);
        map.put(n - 1, a);
        map.put(n - 2, b);
        return a + b;
    }
}
