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
            if (Character.isDigit(str.charAt(i))) {
                String length = "";

                while (i < str.length() && Character.isDigit(str.charAt(i))) {
                    length += str.charAt(i);
                    i++;
                }

                if (str.charAt(i) == ':') {
                    i++;
                }

                int len = Integer.parseInt(length) ;

                String word = "";
                while (i < str.length() && len > 0) {
                    word += str.charAt(i);
                    i++;
                    len--;
                }
                ans.add(word);
                continue;
            }
            i++;
        }
        return ans;
    }
}
