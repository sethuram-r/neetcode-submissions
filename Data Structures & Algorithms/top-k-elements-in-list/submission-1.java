class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) map.merge(nums[i], 1, (o, n) -> o + 1);

        List<Integer>[] repSorted = new ArrayList[nums.length + 1];

        for (var a : map.entrySet()) {
            var arrValue = repSorted[a.getValue()];

            if (arrValue == null) {
                List<Integer> list = new ArrayList<>();
                list.add(a.getKey());
                repSorted[a.getValue()] = list;
            }

            else {
                arrValue.add(a.getKey());
            }
        }

        List<Integer> answer = new ArrayList<>();
        for (int i = repSorted.length - 1; i > 0; i--) {
            var list = repSorted[i];
            if (list != null) {
                for (var a : list) {
                    answer.add(a);
                    if (answer.size() == k)
                        return answer.stream().mapToInt(Integer::intValue).toArray();
                }
            }
        }

        return new int[] {};
    }
}
