class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> bset = new HashSet<>();
        Set<Integer> ans = new HashSet<>();

        for (int i = 0; i < nums2.length; i++) {
            bset.add(nums2[i]);
        }

        for (int i = 0; i < nums1.length; i++) {
            if (bset.contains(nums1[i]))
                ans.add(nums1[i]);
        }

        int[] a = new int[ans.size()];
        int i = 0;

        for (var an : ans) a[i++] = an;
        return a;
    }
}