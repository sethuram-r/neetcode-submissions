class Solution {
    public int romanToInt(String s) {
        Map<String, Integer> map = new HashMap<>();
        map.put("I", 1);
        map.put("V", 5);
        map.put("X", 10);
        map.put("L", 50);
        map.put("C", 100);
        map.put("D", 500);
        map.put("M", 1000);
        // map.put("IV", 4);
        // map.put("IX", 9);
        // map.put("XL", 40);
        // map.put("XC", 90);
        // map.put("CD", 400);
        // map.put("CM", 900);

        int ans = 0;

        for (int i = 0; i < s.length(); i++) {
            var a = String.valueOf(s.charAt(i));

            if (i + 1 < s.length()) {
                var b = String.valueOf(s.charAt(i + 1));
                if (map.get(b) > map.get(a)) {
                    ans += map.get(b) - map.get(a);
                    i++;
                    continue;
                }
            }
            ans += map.get(a);
        }
        return ans;
    }
}