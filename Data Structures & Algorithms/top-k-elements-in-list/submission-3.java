class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) map.merge(nums[i], 1, (o, n) -> o + 1);

        List<Integer>[] repSorted = new ArrayList[nums.length + 1];

        for (var a : map.entrySet()) {
            int c = a.getValue();
            if (repSorted[c] == null)
                repSorted[c] = new ArrayList<Integer>();
            repSorted[c].add(a.getKey());
        }

        int[] answer = new int[k];
        int count = 0;

        for (int i = repSorted.length - 1; i > 0; i--) {
            var list = repSorted[i];
            if (list == null)
                continue;

            for (var a : list) {
                answer[count++] = a;
                if (count == k)
                    return answer;
            }
        }

        return answer;
    }
}
