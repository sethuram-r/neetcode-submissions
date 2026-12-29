class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> s1map = new HashMap<>();
        Map<Character, Integer> s2map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) s1map.merge(s1.charAt(i), 1, (o, n) -> o + 1);

        int i = 0;

        for (int j = 0; j < s2.length(); j++) {
            s2map.merge(s2.charAt(j), 1, (o, n) -> o + 1);

            while (j - i + 1 > s1.length()) {
                var curr = s2map.get(s2.charAt(i));
                if (curr - 1 > 0) {
                    s2map.put(s2.charAt(i), curr - 1);

                } else {
                    s2map.remove(s2.charAt(i));
                }
                i++;
            }

            if (s1map.equals(s2map))
                return true;
        }
        return false;
    }
}
