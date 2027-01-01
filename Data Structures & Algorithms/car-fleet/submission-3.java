class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Integer[] sorter = new Integer[position.length];
        for (int i = 0; i < sorter.length; i++) sorter[i] = i;
        Arrays.sort(sorter, (a, b) -> position[a] - position[b]);

        Deque<Double> stack = new ArrayDeque<>();

        for (int i = 0; i < sorter.length; i++) {
            double time = (double) (target - position[sorter[i]]) / speed[sorter[i]];

            while (!stack.isEmpty() && stack.peek() <= time) stack.pop();

            stack.push(time);
        }
        return stack.size();
    }
}
