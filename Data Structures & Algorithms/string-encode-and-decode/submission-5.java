class Solution {
    public String encode(List<String> strs) {
        var ans = "";

        for (var a : strs) {
            ans += a.length() + ":" + a;
        }
        return ans;
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int colonIndex = str.indexOf(':', i);
            int len = Integer.parseInt(str.substring(i, colonIndex));
            String word = str.substring(colonIndex + 1, colonIndex + len + 1);
            ans.add(word);
            i = colonIndex + len + 1;
        }
        return ans;
    }
}
