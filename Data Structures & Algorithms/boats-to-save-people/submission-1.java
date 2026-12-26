class Solution {
    public int numRescueBoats(int[] nums, int limit) {
        Arrays.sort(nums);

        int i = 0;
        int j = nums.length - 1;
        int count = 0;
        while (i <= j) {
            var sum = nums[i] + nums[j];
            if (sum > limit) {
                j--;
                count++;
            }

            else if (sum <= limit) {
                count++;
                i++;
                j--;
            }
        }

        return count;
    }
}