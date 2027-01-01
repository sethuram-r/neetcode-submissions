class StockSpanner {
    Deque<int[]> stack = new ArrayDeque<>();

    public StockSpanner() {}

    public int next(int price) {
        int count = 1;

        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            var pop = stack.pop();
            count += pop[1];
        }
        stack.push(new int[] {price, count});

        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */