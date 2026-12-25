class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int i = 0;
        var sum = 0;

        for (int j = 0; j < nums.length; j++) {
            sum += nums[j];
            if (sum >= target) {
               
                while (sum - nums[i] >= target) {
                    sum -= nums[i];
                    i++;
                }
                 min = Math.min(min, j - i + 1);
            }
        }

        return (min == Integer.MAX_VALUE) ? 0 : min;
    }
}