class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        int max = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1)
                ans[i] = -1;
            else {
                if (arr[i + 1] > max)
                    max = arr[i + 1];
                ans[i] = max;
            }
        }
        return ans;
    }
}