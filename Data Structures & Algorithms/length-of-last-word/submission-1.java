class Solution {
    public int lengthOfLastWord(String s) {
        int count = 0;
        System.out.println(s.length());
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ') {
                if (count > 0)
                    break;

            } else {
                count += 1;
            }
        }
        return count;
    }
}