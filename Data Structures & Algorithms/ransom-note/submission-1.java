class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] arr = new int[26];

        for (int i = 0; i < magazine.length(); i++) {
            int index = magazine.charAt(i) - 'a';
            arr[index] = ++arr[index];
        }

        for (int j = 0; j < ransomNote.length(); j++) {
            var key = ransomNote.charAt(j);
            var searchIndex = key - 'a';
            if (arr[searchIndex] >= 1) {
                var curr = arr[searchIndex];
                arr[searchIndex] = curr - 1;
            } else {
                return false;
            }
        }
        return true;
    }
}