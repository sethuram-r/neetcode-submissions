class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        Map<Character, Integer> s1map = new HashMap<>();
        Map<Character, Integer> s2map = new HashMap<>();

        for (int i = 0; i < m; i++) s1map.merge(s1.charAt(i), 1, (o, n) -> o + 1);

        for (int j = 0; j < s2.length(); j++) {
            s2map.merge(s2.charAt(j), 1, (o, n) -> o + 1);

            if (j >= m) {
                var key = s2.charAt(j - m);
                var curr = s2map.get(key);
                if (curr - 1 > 0) {
                    s2map.put(key, curr - 1);
                } else {
                    s2map.remove(key);
                }
            }
            if (s1map.equals(s2map))
                return true;
        }

        return false;
    }
}
