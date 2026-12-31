class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int max = 0;

        int i = 0;
        for (int j = 0; j < s.length(); j++) {
            map.merge(s.charAt(j), 1, (o, n) -> o + 1);

            int best = 0;
            for (var a : map.values()) best = Math.max(best, a);

            while ((j - i + 1) - best > k) {
                var curr = map.get(s.charAt(i));
                if (curr - 1 > 0) {
                    map.put(s.charAt(i), curr - 1);
                } else {
                    map.remove(s.charAt(i));
                }
                i++;
            }
            max = Math.max(max, j - i + 1);
        }
        return max;
    }
}
