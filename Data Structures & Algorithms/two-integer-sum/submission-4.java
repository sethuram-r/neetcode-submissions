class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int b = target - nums[i];
            if (map.containsKey(b) && i != map.get(b)) {
                return new int[] {map.get(b), i};
            }
            map.put(nums[i], i);
        }

        return new int[2];
    }
}
