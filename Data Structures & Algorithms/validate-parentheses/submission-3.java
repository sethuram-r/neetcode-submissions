class Solution {
    public boolean isValid(String s) {
        if (s.length() <= 1)
            return false;
        String open = "[({";
        String close = "])}";

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            var bracket = s.charAt(i);

            if (open.contains(String.valueOf(bracket)))
                stack.push(bracket);

            if (close.contains(String.valueOf(bracket))) {
                if (stack.isEmpty())
                    return false;
                var pop = stack.pop();
                var index = open.indexOf(pop);
                if (close.charAt(index) != bracket)
                    return false;
            }
        }
        return stack.isEmpty();
    }
}
