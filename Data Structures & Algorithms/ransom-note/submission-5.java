class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] map = new int[26];

        for (int i = 0; i < magazine.length(); i++) map[magazine.charAt(i) - 'a']++;

        for (int i = 0; i < ransomNote.length(); i++) {
            var k = ransomNote.charAt(i);
            if (map[k - 'a'] <= 0)
                return false;
            map[k - 'a']--;
        }
        return true;
    }
}