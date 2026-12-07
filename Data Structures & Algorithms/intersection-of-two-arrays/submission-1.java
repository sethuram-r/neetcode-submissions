class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] numSet = new int[1001];
        Set<Integer> ans = new HashSet<>();

        for (int i = 0; i < nums2.length; i++) numSet[nums2[i]] = 1;

        for (int j = 0; j < nums1.length; j++) {
            if (numSet[nums1[j]] == 1)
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