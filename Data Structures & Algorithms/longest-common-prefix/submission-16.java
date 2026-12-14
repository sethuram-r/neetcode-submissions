class Solution {
    public String longestCommonPrefix(String[] strs) {
        String lcp = "";
        for (int i = 0; i < strs[0].length(); i++) {
            var a = strs[0].charAt(i);

            for (int j = 1; j < strs.length; j++) {
                if (i > strs[j].length() - 1 || a != strs[j].charAt(i))
                    return lcp;
            }
            lcp += a;
        }
        return lcp;
    }
}