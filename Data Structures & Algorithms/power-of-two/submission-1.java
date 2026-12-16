class Solution {
    public boolean isPowerOfTwo(int n) {
        int rem = 0;

        while (rem == 0 && n >= 1) {
            if (n == 1)
                return true;
            rem = n % 2;
            n = n / 2;
        }
        return false;
    }
}