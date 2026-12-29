class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> operands = new ArrayDeque<>();

        String operators = "+-*/";

        for (int i = 0; i < tokens.length; i++) {
            if (operators.contains(tokens[i])) {
                var op2 = operands.pop();
                var op1 = operands.pop();
                if (tokens[i].equals("+"))
                    operands.push(op1 + op2);
                else if (tokens[i].equals("-"))
                    operands.push(op1 - op2);
                else if (tokens[i].equals("*"))
                    operands.push(op1 * op2);
                else
                   operands.push(op1 / op2);
            } else {
                operands.push(Integer.valueOf(tokens[i]));
            }
        }
        return operands.pop();
    }
}
