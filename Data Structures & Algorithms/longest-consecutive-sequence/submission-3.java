class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) set.add(nums[i]);

        int max = 0;

        for (var a : set) {
            if (set.contains(a - 1))
                continue;
            int count = 1;
            while (set.contains(a + count)) count++;
            max = Math.max(max, count);
        }
        return max;
    }
}
