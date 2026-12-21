class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            while (i < s.length() && !Character.isLetterOrDigit(s.charAt(i))) i++;
            while (j >= 0 && !Character.isLetterOrDigit(s.charAt(j))) j--;

            if (i < s.length() && j >= 0) {
                var a = Character.toLowerCase(s.charAt(i));
                var b = Character.toLowerCase(s.charAt(j));

                if (a != b)
                    return false;
            }

            i++;
            j--;
        }
        return true;
    }
}
