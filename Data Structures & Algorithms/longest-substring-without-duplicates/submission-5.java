class Solution {
    public int lengthOfLongestSubstring(String s) {

        int max = 0;

        for(int i = 0 ; i < s.length(); i++){
            Set<Character> set = new HashSet<>();
            set.add(s.charAt(i));
            for(int j = i+1; j< s.length(); j++){
                if(!set.add(s.charAt(j))){
                    var len = j-i;
                    max = Math.max(max,len);
                    break;
                }
            }
             max = Math.max(max,set.size());
        }
        return max;
        
    }
}
