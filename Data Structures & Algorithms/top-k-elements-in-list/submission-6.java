class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) map.merge(nums[i], 1, (o, n) -> o + 1);

        List<Integer>[] reparr = new List[nums.length + 1];

        for (var a : map.entrySet()) {
            var index = a.getValue();
            if (reparr[index] == null)
                reparr[index] = new ArrayList<>();
            reparr[index].add(a.getKey());
        }

        int[] ans = new int[k];
        int j = 0;
        for (int i = reparr.length - 1; i >= 0 && j < k; i--) {
            if (reparr[i] != null) {
                for (var a : reparr[i]) ans[j++] = a;
            }
        }
        return ans;
    }
}
