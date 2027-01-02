class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) set.add(nums[i]);

        int max = 0;

        for (var a : set) {
            if (set.contains(a - 1))
                continue;
            int len = 1;
            while (set.contains(a + len)) len++;
            max = Math.max(max, len);
        }
        return max;
    }
}
