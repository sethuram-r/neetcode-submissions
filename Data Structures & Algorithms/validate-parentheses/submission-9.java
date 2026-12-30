class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        String open = "[{(";
        String close = "]})";

        for (int i = 0; i < s.length(); i++) {
            if (open.indexOf(s.charAt(i)) >= 0) {
                stack.push(s.charAt(i));
            } else {
                if (stack.isEmpty())
                    return false;
                var pop = stack.pop();
                var index = open.indexOf(pop);
                if (close.charAt(index) != s.charAt(i))
                    return false;
            }
        }
        return stack.isEmpty();
    }
    
}
