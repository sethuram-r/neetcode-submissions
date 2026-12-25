class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0;
        int max = 0;
        for (int j = 0; j < s.length(); j++) {
            var ch = s.charAt(j);

            if (s.substring(i, j).contains(String.valueOf(ch))) {
                var index = s.indexOf(ch, i);
                i = index + 1;
            }
            max = Math.max(max, j - i + 1);
        }

        return max;
    }
}
