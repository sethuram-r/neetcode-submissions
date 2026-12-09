class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) map.merge(nums[i], 1, (o, n) -> o + 1);

        for (var a : map.entrySet()) {
            if (a.getValue() > nums.length / 2)
                return a.getKey();
        }
        return 0;
    }
}