class Solution {
    private void reverse(char[] s, int i, int j) {
        if (i > j)
            return;
        var temp = s[i];
        s[i++] = s[j];
        s[j--] = temp;

        reverse(s, i, j);
    }
    public void reverseString(char[] s) {
        reverse(s, 0, s.length - 1);
    }
}