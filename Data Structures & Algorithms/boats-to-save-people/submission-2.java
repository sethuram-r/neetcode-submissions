class Solution {
    public int numRescueBoats(int[] nums, int limit) {
        Arrays.sort(nums);
        int i = 0;
        int j = nums.length - 1;
        int bcount = 0;

        while (i <= j) {
            var sum = nums[i] + nums[j];
            if (sum > limit) {
                j--;
            }
            else if (sum <= limit) {
                i++;
                j--;
            }
            bcount++;
        }
        return bcount;
    }
}