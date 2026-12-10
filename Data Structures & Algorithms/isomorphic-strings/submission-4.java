class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> map = new HashMap<>();
        Map<Character, Character> alreadyUsed = new HashMap<>();

        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < sb.length(); i++) {
            if (!map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), t.charAt(i));
                sb.setCharAt(i, t.charAt(i));
                if (alreadyUsed.containsKey(t.charAt(i))
                    && alreadyUsed.get(t.charAt(i)) != s.charAt(i)) {
                    return false;
                }
                alreadyUsed.put(t.charAt(i), s.charAt(i));
            } else {
                sb.setCharAt(i, map.get(s.charAt(i)));
            }
        }
        System.out.println(sb.toString());
        return sb.toString().equals(t);
    }
}