class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Deque<Integer> stack = new ArrayDeque<>();

        int i = 0;
        int j = 0;

        while (i <= pushed.length && j < popped.length) {
            while (stack.isEmpty() || stack.peek() != popped[j] && !stack.contains(popped[j])) {
                stack.push(pushed[i]);
                i++;
            }
            if (stack.peek() != popped[j])
                return false;

            stack.pop();
            j++;
        }
        return stack.isEmpty();
    }
}
