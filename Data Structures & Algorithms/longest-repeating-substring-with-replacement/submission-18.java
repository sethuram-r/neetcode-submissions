class Solution {
    public int characterReplacement(String s, int k) {
        int max = 0;

        Map<Character, Integer> map = new HashMap<>();

        int i = 0;

        for (int j = 0; j < s.length(); j++) {
            map.merge(s.charAt(j), 1, (o, n) -> o + 1);

            boolean happened = false;

            int best = 0;

            for (var e : map.entrySet()) best = Math.max(best, e.getValue());

            int count = (j + 1 - i) - best;
            if (count <= k) {
                max = Math.max(max, (j + 1 - i));
                happened = true;
            } else {
                var curr = map.get(s.charAt(i));
                if (curr - 1 == 0)
                    map.remove(s.charAt(i));
                else
                    map.put(s.charAt(i), curr - 1);
                i++;
            }
        }

        return max;
    }
}
