class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();

        String operation = "+CD";

        for (int i = 0; i < operations.length; i++) {
            if (operation.indexOf(operations[i]) >= 0) {
                switch (operations[i]) {
                    case "+" -> {
                        var op2 = stack.pop();
                        var op1 = stack.pop();
                        var result = op1 + op2;
                        stack.push(op1);
                        stack.push(op2);
                        stack.push(result);
                    }
                    case "D" -> stack.push(2 * stack.peek());
                    default -> stack.pop();
                }
            } else {
                stack.push(Integer.valueOf(operations[i]));
            }
        }

        int sum = 0;
        for (var a : stack) sum += a;
        return sum;
    }
}