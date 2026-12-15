class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> aset = new HashSet<>();
        Set<Integer> bset = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) aset.add(nums1[i]);
        for (int i = 0; i < nums2.length; i++) bset.add(nums2[i]);

        List<Integer> alist = new ArrayList<>();
        List<Integer> blist = new ArrayList<>();

        for (var a : aset)
            if (!bset.contains(a))
                alist.add(a);

        for (var b : bset)
            if (!aset.contains(b))
                blist.add(b);

        List<List<Integer>> answer = new ArrayList<>();

        answer.add(alist);
        answer.add(blist);
        return answer;
    }
}