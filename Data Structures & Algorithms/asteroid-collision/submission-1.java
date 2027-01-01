class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < asteroids.length; i++) {
            boolean alive = true;
            while (!stack.isEmpty() && stack.peek() > 0 && asteroids[i] < 0 && alive) {
                var peak = Math.abs(stack.peek());
                var val = Math.abs(asteroids[i]);
                if (peak < val) {
                    stack.pop();
                } else if (peak == val) {
                    stack.pop();
                    alive = false;
                } else {
                    alive = false;
                }
            }

            if (alive) {
                stack.push(asteroids[i]);
            }
        }

        int[] result = new int[stack.size()];
        int i = result.length - 1;
        while (!stack.isEmpty()) {
            result[i--] = stack.pop();
        }
        return result;
    }
}