class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        s = s.toLowerCase();

        while (i < j) {
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;
            var a = s.charAt(i);
            var b = s.charAt(j);
            if (a != b)
                return false;
            i++;
            j--;
        }
        return true;
    }
}
