class Solution {
    public String encode(List<String> strs) {
        String encodedString = "";

        for (var a : strs) {
            encodedString += a.length() + ":" + a;
        }

        return encodedString;
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();

        int i = 0;

        while (i < str.length()) {
            int separatorIndex = str.indexOf(':', i);
            int length = Integer.parseInt(str.substring(i, separatorIndex));
            decoded.add(str.substring(separatorIndex + 1, separatorIndex + length + 1));
            i = separatorIndex + length + 1;
        }
        return decoded;
    }
}
