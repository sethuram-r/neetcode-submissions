class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> num1Set = new HashSet<>();
        Set<Integer> num2Set = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            num1Set.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            num2Set.add(nums2[i]);
        }

        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> num1List = new ArrayList<>();
        List<Integer> num2List = new ArrayList<>();

        for (var a : num1Set) {
            if (!num2Set.contains(a)) {
                num1List.add(a);
            }
        }

        for (var b : num2Set) {
            if (!num1Set.contains(b)) {
                num2List.add(b);
            }
        }

        answer.add(num1List);
        answer.add(num2List);
        return answer;
    }
}