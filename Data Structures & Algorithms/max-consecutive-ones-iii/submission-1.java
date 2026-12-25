class Solution {
    public int longestOnes(int[] nums, int k) {
        int max = 0;

        int i = 0;
        var zcount = 0;
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] == 0)
                zcount++;

            if (zcount > k) {
                while (zcount > k) {
                    if (nums[i] == 0)
                        zcount--;
                    i++;
                }
            }

            max = Math.max(max, j - i + 1);
        }

        return max;
    }
}