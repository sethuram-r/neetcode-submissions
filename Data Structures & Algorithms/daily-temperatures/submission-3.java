class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];

        Deque<Integer> stack = new ArrayDeque<>();

        for (int j = 0; j < temperatures.length; j++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[j]) {
                var pop = stack.pop();
                result[pop] = j - pop;
            }

            if (stack.isEmpty() || temperatures[stack.peek()] >= temperatures[j])
                stack.push(j);
        }
        return result;
    }
}
