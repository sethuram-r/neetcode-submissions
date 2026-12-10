class Solution {
    public int removeElement(int[] nums, int val) {
        int i = 0;
        int j = 0;
        int n = nums.length;

        while (i < n && j < n) {
            while (j < n && nums[j] == val) j++;
            if (j < n)
                nums[i++] = nums[j++];
        }
        return i;
    }
}