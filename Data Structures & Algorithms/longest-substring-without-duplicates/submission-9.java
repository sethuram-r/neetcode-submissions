class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int i = 0;

        var sub = "";

        for (int j = i; j < s.length(); j++) {
            sub = s.substring(i, j);
            if (sub.contains(String.valueOf(s.charAt(j)))) {
                var index = s.indexOf(s.charAt(j), i);
                i = index + 1;
            }
            max = Math.max(max, j - i + 1);
        }
        return max;
    }
}
