class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        int[] smap = new int[26];
        int[] tmap = new int[26];

        for (int i = 0; i < s.length(); i++) {
            smap[s.charAt(i)-'a'] = smap[s.charAt(i)-'a'] +1;
        }

        for (int j = 0; j < t.length(); j++) {
            tmap[t.charAt(j)-'a'] = tmap[t.charAt(j)-'a'] +1;
        }
        return Arrays.equals(smap,tmap);
    }
}
