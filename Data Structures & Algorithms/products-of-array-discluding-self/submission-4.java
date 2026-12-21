class Solution {
    public int[] productExceptSelf(int[] nums) {
        int total = 1;
        int zero = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0)
                total *= nums[i];
            else
                zero++;
        }

        for (int i = 0; i < nums.length; i++) {
            if (zero == 1) {
                nums[i] = (nums[i] == 0) ? total : 0;
            }
            else if (zero > 1) {
                nums[i] = 0;
            } else {
                nums[i] = total / nums[i];
            }
        }
        return nums;
    }
}
