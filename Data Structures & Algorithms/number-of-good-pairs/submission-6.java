class Solution {
    public int numIdenticalPairs(int[] nums) {
        int[] map = new int[101];

        for (int i = 0; i < nums.length; i++) map[nums[i]]++;

        int count = 0;

        for (int i = 0; i < map.length; i++) {
            var v = map[i];
            if (map[i] > 0)
                count += v * (v - 1) / 2;
        }

        return count;
    }
}