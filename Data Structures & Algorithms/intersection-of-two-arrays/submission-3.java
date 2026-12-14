class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        boolean[] aset = new boolean[1001];
        boolean[] bset = new boolean[1001];

        for (int i = 0; i < nums1.length; i++) {
            aset[nums1[i]] = true;
        }

        for (int j = 0; j < nums2.length; j++) {
            bset[nums2[j]] = true;
        }

        List<Integer> ans  = new ArrayList<>();
      
        for (int i = 0; i < aset.length; i++) {
            if (aset[i] == true && aset[i] == bset[i]) {
                ans.add(i);
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}