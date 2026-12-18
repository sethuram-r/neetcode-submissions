class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> buckets = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            Map<Character, Integer> local = new HashMap<>();
            for (int j = 0; j < strs[i].length(); j++) {
                local.merge(strs[i].charAt(j), 1, (o, n) -> o + 1);
            }

            buckets.computeIfAbsent(local, k -> new ArrayList<>()).add(strs[i]);
        }

        List<List<String>> list = new ArrayList<>();

        for (var b : buckets.values()) {
            list.add(b);
        }
        return list;
    }
}
