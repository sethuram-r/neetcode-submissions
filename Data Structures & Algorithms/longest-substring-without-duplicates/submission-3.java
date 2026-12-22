class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0;
        int j = i + 1;
        int n = s.length();

        int max = 0;

        while (i < n && j < n) {
            while (i < n && j < n && !s.substring(i, j).contains(String.valueOf(s.charAt(j)))) {
                j++;
            }

            var sub = s.substring(i, j);
            max = Math.max(max, sub.length());

            if (j < n)
                i = s.indexOf(String.valueOf(s.charAt(j)), i);
            i++;
            j++;
        }
        return (s.length() == 1) ? 1 : max;
    }
}
