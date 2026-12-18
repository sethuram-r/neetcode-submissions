class Solution {
    public void reverseString(char[] nums) {
        int i = 0;
        int j = nums.length - 1;

        while (i <= j) {
            var temp = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temp;
        }
    }
}