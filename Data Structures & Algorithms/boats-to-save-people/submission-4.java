class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);

        int i = 0;
        int j = people.length - 1;
        int bcount = 0;
        while (i <= j) {
            var sum = people[i] + people[j];
            bcount++;
            if (sum <= limit) {
                i++;
                j--;
            } else {
                j--;
            }
        }
        return bcount;
    }
}