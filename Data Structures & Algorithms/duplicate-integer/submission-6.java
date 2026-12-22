class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.merge(nums[i], 1, (o, n) -> o + 1);
        }

        for (var a : map.values()) {
            if (a > 1)
                return true;
        }
        return false;
    }
}