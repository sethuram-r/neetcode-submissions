class Solution {
    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        for (var a : strs) {
            str.append(a.length() + ":" + a);
        }
        return str.toString();
    }

    public List<String> decode(String str) {
        List<String> words = new ArrayList<>();

        for (int j = 0; j < str.length(); j++) {
            if (Character.isDigit(str.charAt(j))) {
                int sIndex = str.indexOf(":", j);
                var wlength = Integer.parseInt(String.valueOf(str.substring(j, sIndex)));
                var word = str.substring(sIndex + 1, sIndex + wlength + 1);
                words.add(word);
                j = sIndex + wlength;
            }
        }
        return words;
    }
}
