class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        String operators = "+-*/";

        for (int i = 0; i < tokens.length; i++) {
            if (operators.indexOf(tokens[i]) >= 0) {
                var op2 = stack.pop();
                var op1 = stack.pop();
                switch (tokens[i]) {
                    case "+" -> stack.push(op1 + op2);

                    case "-" -> stack.push(op1 - op2);

                    case "*" -> stack.push(op1 * op2);

                    default -> stack.push(op1 / op2);
                }
            } else {
                stack.push(Integer.valueOf(tokens[i]));
            }
        }
        return stack.pop();
    }
}
