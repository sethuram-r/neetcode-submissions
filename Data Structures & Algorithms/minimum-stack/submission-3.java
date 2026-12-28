class MinStack {
    Deque<Integer> stack = new ArrayDeque<Integer>();
    Deque<Integer> min = new ArrayDeque<Integer>();

    public MinStack() {}

    public void push(int val) {
        stack.push(val);

        while (!min.isEmpty() && min.peek() < val) {
            stack.push(min.pop());
        }
        min.push(val);
        while (stack.peek() != val) min.push(stack.pop());
    }

    public void pop() {
        if (!stack.isEmpty()) {
            var speek = stack.peek();
            while (!min.isEmpty() && !min.peek().equals(speek) ) stack.push(min.pop());
            if (!min.isEmpty())
                min.pop();
            while (!stack.peek().equals(speek)) min.push(stack.pop());
            stack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return min.peek();
    }
}