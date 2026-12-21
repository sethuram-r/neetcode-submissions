class Solution {
    public int maxArea(int[] heights) {
        int max = 0;

        int i = 0;
        int j = heights.length - 1;

        while (i != j) {
            var dist = j - i;
            var area = dist * Math.min(heights[i], heights[j]);
            max = Math.max(area, max);

            if (heights[i] <= heights[j])
                i++;
            else
                j--;
        }

        return max;
    }
}
