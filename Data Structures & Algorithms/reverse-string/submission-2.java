class Solution {
    public void reverseString(char[] s) {
        int n = s.length;
        int cutoff = n/2;

        for (int i = n - 1; i >= cutoff; i--) {
            int swap = n - 1 - i;
            var temp = s[i];
            s[i] = s[swap];
            s[swap] = temp;
        }
    }
}