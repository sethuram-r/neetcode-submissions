class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        Map<Character, Integer> map = new HashMap<>();

        for (var cha : t.toCharArray()) map.merge(cha, 1, (o, n) -> o + 1);

        for (var ch : s.toCharArray()) {
            if (map.containsKey(ch)) {
                var curr = map.get(ch);
                if (curr > 1) {
                    map.put(ch, curr - 1);
                } else {
                    map.remove(ch);
                }
            } else {
                return false;
            }
        }
        return map.isEmpty();
    }
}

// racecar  carrace
// racecar  c-2,r-2,a-2,e-1
// 1 - r -> in map it exists so curr =2 new curr = 1
// 2- a -> in map it exists so curr =2 new curr = 1
// 3 - c -> in map it exists so curr =2 new curr = 1
// 4 - e -> in map it exists so curr =1 since curr is 1 will remove this from map
// 5 - c -> in map it exists so curr =1 since curr is 1 will remove this from map
// 6 - a -> in map it exists so curr =1 since curr is 1 will remove this from map
// f - r -> in map it exists so curr =1 since curr is 1 will remove this from map
