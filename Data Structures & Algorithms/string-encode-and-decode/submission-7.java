class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (var a : strs) sb.append(a.length() + ":" + a);
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> answer = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int separatorIndex = str.indexOf(':', i);
            int length = Integer.parseInt(str.substring(i, separatorIndex));
            String word = str.substring(separatorIndex + 1, separatorIndex + length + 1);
            answer.add(word);
            i = separatorIndex + length + 1;
        }
        return answer;
    }
}
