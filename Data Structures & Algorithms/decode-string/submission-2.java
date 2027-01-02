class Solution {
    public String decodeString(String s) {
        Deque<Integer> count = new ArrayDeque<>();
        Deque<StringBuilder> outer = new ArrayDeque<>();

        StringBuilder curr = new StringBuilder();
        int k = 0;

        for (var ch : s.toCharArray()) {
            if (Character.isDigit(ch))
                k = k * 10 + ch - '0';
            else if (ch == '[') {
                count.push(k);
                outer.push(curr);
                curr = new StringBuilder();
                k = 0;
            } else if (ch == ']') {
                var inner = curr.toString();
                curr = outer.pop();
                curr.append(inner.repeat(count.pop()));
            } else
                curr.append(ch);
        }
        return curr.toString();
    }
}