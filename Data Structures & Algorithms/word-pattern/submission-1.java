class Solution {
    public boolean wordPattern(String pattern, String s) {
        Map<String, String> pTos = new HashMap<>();
        Map<String, String> sTop = new HashMap<>();

        String[] arr = s.split("\\s+");

        if (pattern.length() != arr.length)
            return false;

        System.out.println(Arrays.toString(arr));

        for (int i = 0; i < pattern.length(); i++) {
            var p = String.valueOf(pattern.charAt(i));
            var word = arr[i];
            if (pTos.containsKey(p) && !pTos.get(p).equals(word))
                return false;
            if (sTop.containsKey(word) && !sTop.get(word).equals(p))
                return false;
            pTos.put(p, word);
            sTop.put(word, p);
        }
        return true;
    }
}