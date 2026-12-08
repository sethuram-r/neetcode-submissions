class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 1)
            return strs[0];
        int i = 0;
        String lcp = "";
        while (i < strs[0].length()) {
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != strs[0].charAt(i)) {
                    return lcp;
                }
            }
            lcp += strs[0].charAt(i);
            i++;
        }

        return lcp;
    }
}