class Solution {
    public int maxVowels(String s, int k) {
        Set<Character> vowels = new HashSet<>();
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');

        int i = 0;

        int vcount = 0;
        int max = 0;

        for (int j = 0; j < s.length(); j++) {
            if (vowels.contains(s.charAt(j)))
                vcount++;

            while ((j - i + 1) > k) {
                if (vowels.contains(s.charAt(i)))
                    vcount--;
                i++;
            }
            max = Math.max(max, vcount);
        }
        return max;
    }
}