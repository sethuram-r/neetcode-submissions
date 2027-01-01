class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Deque<Integer> stack = new ArrayDeque<>();

        Set<Integer> added = new HashSet<>();

        int i = 0;
        int j = 0;

        while (i <= pushed.length && j < popped.length) {
            while (stack.isEmpty() || stack.peek() != popped[j] && !added.contains(popped[j])) {
                stack.push(pushed[i]);
                added.add(pushed[i]);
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
