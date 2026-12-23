class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0;
        int max = 0;

        for (int j = 0; j < s.length(); j++) {
            if (s.substring(i, j).contains(String.valueOf(s.charAt(j)))) {
                int index = s.indexOf(String.valueOf(s.charAt(j)), i);
                i = index + 1;
            }
            max = Math.max(max, j - i + 1);
        }
        return max;
    }
}
