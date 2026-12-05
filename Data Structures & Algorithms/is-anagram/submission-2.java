class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        int[] maps = new int[26];

        for (int i = 0; i < t.length(); i++) {
            maps[t.charAt(i) - 'a']++;
        }

        for (int j = 0; j < s.length(); j++) {
            if (maps[s.charAt(j) - 'a'] > 0) {
                maps[s.charAt(j) - 'a']--;
            } else {
                return false;
            }
        }

        return true;
    }
}
