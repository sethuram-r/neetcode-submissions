class Solution {
    private void reverse(char[] s, int index) {
        if (index < 0)
            return;
        char a = s[index];

        reverse(s, index - 1);
        s[s.length - 1 - index] = a;
    }
    public void reverseString(char[] s) {
        reverse(s, s.length - 1);
    }
}