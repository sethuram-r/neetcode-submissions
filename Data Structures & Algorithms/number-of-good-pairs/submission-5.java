class Solution {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) map.merge(nums[i], 1, (o, n) -> o + 1);

        int count = 0;

        for (var a : map.values()) count += a * (a - 1) / 2;

        return count;
    }
}