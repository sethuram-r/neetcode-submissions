class Solution {
    public int[] getConcatenation(int[] nums) {

        int n = nums.length;
        int ansLength = 2* n;
        
        int[] ans = new int[ansLength];

        for(int i=0; i < ansLength ; i++){
            if(i< n){
                ans[i] = nums[i];
            }
            else{
                ans[i] = nums[i-n];
            }
        } 
        return ans;
    }
}

// inp[] = [1,2,3] n = 3 and anslen = 6 ans = [0,0,0,0,0,0]
// index i 0 -> ans[0] =1
// index i 1 -> ans[1] =2
// index i 2 -> ans[2] =3
// index i 3 -> ans[3-3] =1
// index i 4 -> ans[4-3] =2
// index i 5 -> ans[5-3] =3
// 