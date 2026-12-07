class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> numSet = new HashSet<>();
        Set<Integer> ans = new HashSet<>();

        for (int i = 0; i < nums2.length; i++) {
            if (!numSet.contains(nums2[i]))
                numSet.add(nums2[i]);
        }

        for (int j = 0; j < nums1.length; j++) {
            if (ans.contains(nums1[j]))
                continue;

            if (numSet.contains(nums1[j]))
                ans.add(nums1[j]);
        }

        int[] ansr = new int[ans.size()];
        int k = 0;

        for (var a : ans) {
            ansr[k++] = a;
        }
        return ansr;
    }
}