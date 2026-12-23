class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        int[] map = new int[27];

        for (int i = 0; i < t.length(); i++) map[t.charAt(i) - 'a']++;
        for (int j = 0; j < s.length(); j++) {
            if (map[s.charAt(j) - 'a'] <= 0)
                return false;
            map[s.charAt(j) - 'a']--;
        }
        return true;
    }
}
