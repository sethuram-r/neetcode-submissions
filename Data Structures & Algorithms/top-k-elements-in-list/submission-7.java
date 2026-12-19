class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) map.merge(nums[i], 1, (o, n) -> o + 1);

        List<Integer>[] sarr = new ArrayList[nums.length + 1];

        for (var a : map.entrySet()) {
            if (sarr[a.getValue()] == null)
                sarr[a.getValue()] = new ArrayList<>();
            sarr[a.getValue()].add(a.getKey());
        }

        int[] ans = new int[k];

        int i = 0;
        for (int j = sarr.length - 1; j >= 0 && i < k; j--) {
            if (sarr[j] != null) {
                var list = sarr[j];
                for (var a : list) ans[i++] = a;
            }
        }
        return ans;
    }
}
