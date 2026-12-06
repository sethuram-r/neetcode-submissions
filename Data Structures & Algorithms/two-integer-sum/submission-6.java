class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int j = 0; j < nums.length; j++) {
            var b = target - nums[j];
            if (map.containsKey(b)) {
                var bIndex = map.get(b);
                if (j != bIndex)
                    return new int[] {j, bIndex};
            }
        }

        return new int[] {};
    }
}
