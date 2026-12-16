class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < magazine.length(); i++)
            map.merge(magazine.charAt(i), 1, (o, n) -> o + 1);

        for (int i = 0; i < ransomNote.length(); i++) {
            var k = ransomNote.charAt(i);
            if (!map.containsKey(k))
                return false;
            var curr = map.get(k);
            if (curr - 1 == 0) {
                map.remove(k);
            } else {
                map.put(k, curr - 1);
            }
        }
        return true;
    }
}