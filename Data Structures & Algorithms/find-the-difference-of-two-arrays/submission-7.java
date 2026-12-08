class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        int[] num1Unique = new int[2001];
        int[] num2Unique = new int[2001];

        for (int i = 0; i < nums1.length; i++) {
            num1Unique[nums1[i] + 1000] = 1;
        }

        for (int j = 0; j < nums2.length; j++) {
            num2Unique[nums2[j] + 1000] = 1;
        }

        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> num1List = new ArrayList<>();
        List<Integer> num2List = new ArrayList<>();

        for (int k = 0; k < 2001; k++) {
            if (num1Unique[k] == 1 && num2Unique[k] != 1) {
                num1List.add(k - 1000);
            }
        }

        for (int j = 0; j < 2001; j++) {
            if (num2Unique[j] == 1 && num1Unique[j] != 1) {
                num2List.add(j - 1000);
            }
        }

        answer.add(num1List);
        answer.add(num2List);
        return answer;
    }
}