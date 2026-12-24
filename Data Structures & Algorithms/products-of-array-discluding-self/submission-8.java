class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        int zero = 0;
        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zero++;
                continue;
            }
            prod *= nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            if (zero == 1) {
                ans[i] = (nums[i] == 0) ? prod : 0;
            } else if (zero > 1) {
                ans[i] = 0;
            } else
                ans[i] = prod / nums[i];
        }
        return ans;
    }
}
