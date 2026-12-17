class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] arr = s.split(" ");

        if (pattern.length() != arr.length)
            return false;

        Map<Character, String> pTow = new HashMap<>();
        Map<String, Character> wTop = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            var a = pattern.charAt(i);
            var b = arr[i];
            if (pTow.containsKey(a) && !pTow.get(a).equals(b))
                return false;
            if (wTop.containsKey(b) && wTop.get(b) != a)
                return false;
            pTow.put(a, b);
            wTop.put(b, a);
        }
        return true;
    }
}