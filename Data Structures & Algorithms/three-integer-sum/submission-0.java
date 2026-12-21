class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> anset = new HashSet<>();
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) map.put(nums[i], i);

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                var z = -(nums[i] + nums[j]);
                if (map.containsKey(z) && map.get(z) > j) {
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(z);
                    list.sort(Comparator.naturalOrder());
                    anset.add(list);
                }
            }
        }

        return List.copyOf(anset);
    }
}
