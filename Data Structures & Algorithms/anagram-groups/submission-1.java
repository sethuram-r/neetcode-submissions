class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> gmap = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            Map<Character, Integer> cmap = new HashMap<>();
            for (int j = 0; j < strs[i].length(); j++) {
                cmap.merge(strs[i].charAt(j), 1, (o, n) -> o + 1);
            }
            gmap.computeIfAbsent(cmap, k -> new ArrayList<>()).add(strs[i]);
        }

        List<List<String>> answer = new ArrayList<>();
        for (var a : gmap.values()) {
            answer.add(a);
        }
        return answer;
    }
}
