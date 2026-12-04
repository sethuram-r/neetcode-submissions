class Solution {
    public int numIdenticalPairs(int[] nums) {
        
        Map<Integer, Integer> map = new HashMap();
        for (int i = 0; i < nums.length; i++) {
            map.merge(nums[i], 1, (o, n) -> o + 1);
        }

        int count = 0;

        for (int j = 0; j < nums.length; j++) {
            if (map.containsKey(nums[j])) {
                var curr = map.get(nums[j]);
                curr--;
                count += curr;
                if (curr > 0) {
                    map.put(nums[j], curr);
                } else {
                    map.remove(nums[j]);
                }
            }
        }
        return count;
    }
}