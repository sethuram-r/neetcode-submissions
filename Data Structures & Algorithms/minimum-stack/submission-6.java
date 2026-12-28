class MinStack {
    Deque<Integer> stack = new ArrayDeque<Integer>();
    Deque<Integer> min = new ArrayDeque<Integer>();

    public MinStack() {}

    public void push(int val) {
        stack.push(val);
        min.push(min.isEmpty() ? val : Math.min(val, min.peek()));
    }

    public void pop() {
        if (!stack.isEmpty()) {
            var pop = stack.pop();
            min.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return min.peek();
    }
}