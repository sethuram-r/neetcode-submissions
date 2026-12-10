class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> map = new HashMap<>();
        Map<Character, Character> alreadyUsed = new HashMap<>();

        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < sb.length(); i++) {
            Character a = s.charAt(i);
            Character b = t.charAt(i);
            if (!map.containsKey(a)) {
                if (alreadyUsed.containsKey(b) && alreadyUsed.get(b) != a)
                    return false;
                map.put(a, b);
                sb.setCharAt(i, b);
                alreadyUsed.put(t.charAt(i), s.charAt(i));
            } else {
                sb.setCharAt(i, map.get(a));
            }
        }
        return sb.toString().equals(t);
    }
}