class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < magazine.length(); i++) {
            map.merge(magazine.charAt(i), 1, (o, n) -> o + 1);
        }

        for (int j = 0; j < ransomNote.length(); j++) {
            var key = ransomNote.charAt(j);
            if (map.containsKey(key)) {
                var curr = map.get(key);
                if (curr > 1) {
                    map.put(key, --curr);
                } else {
                    map.remove(key);
                }
            } else {
                return false;
            }
        }
        return true;
    }
}