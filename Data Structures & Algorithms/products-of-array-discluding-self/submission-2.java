class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];

        var prod = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            var curr = nums[i];
            ans[i] = prod;
            prod = prod * curr;
        }
        prod = 1;
        for (int i = 0; i < nums.length; i++) {
            var curr = nums[i];
            ans[i] *= prod;
            prod = prod * curr;
        }

        return ans;
    }
}
