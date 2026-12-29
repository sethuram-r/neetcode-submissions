class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();

        String operation = "+DC";

        for (int i = 0; i < operations.length; i++) {
            if (operation.contains(operations[i])) {
                switch (operations[i]) {
                    case "+" -> {
                        var op2 = stack.pop();
                        var op1 = stack.pop();
                        var sum = op1 + op2;
                        stack.push(op1);
                        stack.push(op2);
                        stack.push(sum);
                    }
                    case "D" -> {
                        var op = stack.pop();
                        var doubl = op * 2;
                        stack.push(op);
                        stack.push(doubl);
                    }
                    default -> {
                        stack.pop();
                    }
                }
            }else{
                 stack.push(Integer.valueOf(operations[i]));
            }
        }
        int sum = 0;

        for (var val : stack) sum += val;
        return sum;
    }
}