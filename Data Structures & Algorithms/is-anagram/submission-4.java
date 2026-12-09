class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            map.merge(t.charAt(i), 1, (o, n) -> o + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                var curr = map.get(s.charAt(i));
                if (curr - 1 > 0)
                    map.put(s.charAt(i), curr - 1);
                else {
                    map.remove(s.charAt(i));
                }
            } else {
                return false;
            }
        }
        return map.isEmpty();
    }
}
