class Solution {
    public int numIdenticalPairs(int[] nums) {

        int[] map = new int[101];
        for (int i = 0; i < nums.length; i++) {
            map[nums[i]]++;
        }

        int count = 0;

        for (int j = 0; j < nums.length; j++) {

            if (map[nums[j]] >0) {
                map[nums[j]]--;
                count += map[nums[j]];
            }
        }
        return count;
    }
}