class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        int[] map = new int[26];

        for (int i = 0; i < t.length(); i++) {
            map[t.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {
            if (map[s.charAt(i) - 'a'] > 0) {
                map[s.charAt(i) - 'a']--;
            } else {
                return false;
            }
        }
        return true;
    }
}
