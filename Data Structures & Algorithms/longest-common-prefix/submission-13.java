class Solution {
    public String longestCommonPrefix(String[] strs) {
        String lcp = "";

        int i = 0;

        while (i < strs[0].length()) {
            var ref = strs[0].charAt(i);

            for (int j = 1; j < strs.length; j++) {
                if (strs[j].length()-1 < i  || ref != strs[j].charAt(i))
                    return lcp;
            }
            lcp += ref;
            i++;
        }

        return lcp;
    }
}