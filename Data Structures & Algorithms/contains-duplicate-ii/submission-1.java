class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            var key = nums[i];
            if (map.containsKey(key)) {
                var prev = map.get(key);
                var dist = i - prev;
                if (dist <= k)
                    return true;
            }
            map.put(key, i);
        }
        return false;
    }
}