class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0;

        for (int j = 0; j < t.length() && i < s.length(); j++) {
            var a = s.charAt(i);
            var b = t.charAt(j);

            if (a == b)
                i++;
        }

        return (i < s.length()) ? false : true;
    }
}