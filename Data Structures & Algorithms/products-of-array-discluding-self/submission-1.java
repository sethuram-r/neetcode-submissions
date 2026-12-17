class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];

        var prod = 1;
        for (int i = 0; i < nums.length; i++) {
            var curr = nums[i];
            prefix[i] = prod;
            prod = prod * curr;
        }
        prod = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            var curr = nums[i];
            suffix[i] = prod;
            prod = prod * curr;
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = prefix[i] * suffix[i];
        }

        return nums;
    }
}
