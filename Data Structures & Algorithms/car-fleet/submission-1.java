class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;

        // Fix 1: line the cars up by position, closest to target first
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> position[a] - position[b]);

        Deque<Double> stack = new ArrayDeque<>();

        for (int i = 0; i < idx.length; i++) {
            double time = (double) (target - position[idx[i]]) / speed[idx[i]];

            while (!stack.isEmpty() && stack.peek() < time) {
                stack.pop();
            }
            if (stack.isEmpty() || stack.peek() > time) {
                stack.push(time);
            }
        }
        return stack.size();
    }
}
