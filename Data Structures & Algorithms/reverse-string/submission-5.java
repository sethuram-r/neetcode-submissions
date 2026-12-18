class Solution {
    private void reverse(char[] nums, int i, int j) {
        if (i > j)
            return;
        var temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
        reverse(nums, i + 1, j - 1);
    }
    public void reverseString(char[] nums) {
        int i = 0;
        int j = nums.length - 1;
        reverse(nums, i, j);
    }
}

// class Solution {
//     public void reverseString(char[] nums) {
//         int i = 0;
//         int j = nums.length - 1;

//         while (i <= j) {
//             var temp = nums[i];
//             nums[i++] = nums[j];
//             nums[j--] = temp;
//         }
//     }
// }