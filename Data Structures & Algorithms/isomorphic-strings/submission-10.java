class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> sTot = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            Character a = s.charAt(i);
            Character b = t.charAt(i);
            if (sTot.containsKey(a) && sTot.get(a) != b)
                return false;
            if (tToS.containsKey(b) && tToS.get(b) != a)
                return false;
            sTot.put(a, b);
            tToS.put(b, a);
        }
        return true;
    }
}