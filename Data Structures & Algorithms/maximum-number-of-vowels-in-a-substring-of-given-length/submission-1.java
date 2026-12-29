class Solution {
    public int maxVowels(String s, int k) {
        String vowels = "aeiou";

        int max = 0;
        int vcount = 0;

        int i = 0;

        for (int j = 0; j < s.length(); j++) {
            var cha = String.valueOf(s.charAt(j));
            if (vowels.contains(cha))
                vcount++;

            while (j - i + 1 > k) {
                if (vowels.contains(String.valueOf(s.charAt(i))))
                    vcount--;
                i++;
            }

            max = Math.max(max, vcount);
        }
        return max;
    }
}
