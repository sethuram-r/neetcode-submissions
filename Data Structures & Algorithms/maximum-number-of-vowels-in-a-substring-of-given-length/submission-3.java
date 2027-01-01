class Solution {
    public int maxVowels(String s, int k) {
        String vowels = "aeiou";

        int vcount = 0;
        int max = 0;

        int i = 0;
        for (int j = 0; j < s.length(); j++) {
            if (vowels.indexOf(s.charAt(j)) >= 0) {
                vcount++;
            }

            while (j - i + 1 > k) {
                if (vowels.indexOf(s.charAt(i)) >= 0)
                    vcount--;
                i++;
            }

            max = Math.max(max, vcount);
        }
        return max;
    }
}
