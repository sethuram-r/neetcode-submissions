class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            var b = target - nums[i];
            if (map.containsKey(b)) {
                var bIndex = map.get(b);
                if (i!= bIndex)
                    return new int[] {bIndex, i};
            }
            map.put(nums[i], i);
        }

        return new int[] {};
    }
}
