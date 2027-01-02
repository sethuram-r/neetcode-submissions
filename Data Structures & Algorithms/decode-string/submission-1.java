class Solution {
    public String decodeString(String s) {
        Deque<String> stack = new ArrayDeque<>();
        int i = 0;
        while (i < s.length()) {
            if (Character.isDigit(s.charAt(i))) {
                var openIndex = s.indexOf('[', i);
                var num = s.substring(i, openIndex);
                stack.push(num);
                i = openIndex;
            }

            if (s.charAt(i) != ']' && !Character.isDigit(s.charAt(i)) && s.charAt(i) != '[') {
                String temp = String.valueOf(s.charAt(i));

                while (!stack.isEmpty() && !Character.isDigit(stack.peek().charAt(0))) {
                    temp = stack.pop() + temp;
                }

                stack.push(temp);
            }

            if (s.charAt(i) == ']' && !stack.isEmpty()) {
                var cha = String.valueOf(stack.pop());
                var count = Integer.valueOf(stack.pop());

                var result = cha.repeat(count);

                while (!stack.isEmpty() && !Character.isDigit(stack.peek().charAt(0))) {
                    result = stack.pop() + result;
                }

                stack.push(result);
            }
            i++;
        }
        return stack.pop();
    }
}