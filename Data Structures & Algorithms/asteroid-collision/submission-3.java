class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < asteroids.length; i++) {
            boolean alive = true;
            while (!stack.isEmpty() && stack.peek() > 0 && asteroids[i] < 0 && alive) {
                var a = Math.abs(stack.peek());
                var b = Math.abs(asteroids[i]);
                if (a <= b)
                    stack.pop();
                if (a >= b)
                    alive = false;
            }

            if (alive)
                stack.push(asteroids[i]);
        }

        int[] result = new int[stack.size()];
        int i = result.length-1;
        for (var a : stack) result[i--] = a;

        return result;
    }
}