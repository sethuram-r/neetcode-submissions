class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];

        int prod = 1;

        for (int j = nums.length - 1; j >= 0; j--) {
            var curr = nums[j];
            ans[j] = prod;
            prod *= nums[j];
        }
        prod = 1;
        for (int i = 0; i < nums.length; i++) {
            var curr = nums[i];
            ans[i] *= prod;
            prod *= nums[i];
        }

        return ans;
    }
}
