class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.merge(nums[i], 1, (o, n) -> o + 1);
            if (map.containsKey(nums[i])) {
                int curr = map.get(nums[i]);
                if (curr > nums.length / 2)
                    return nums[i];
            }
        }
        return 0;
    }
}