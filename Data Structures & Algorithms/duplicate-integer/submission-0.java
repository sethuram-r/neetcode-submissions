class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length < 2)
            return false;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.merge(nums[i], 1, (o, n) -> o + 1);
        }
        for (var v : map.values()) {
            if (v > 1)
                return true;
        }
        return false;
    }
}

//[1,1,2] length =3
// i = 0 map - 1,1
//i =1 map - 1,2
//i =2 map - 2 -1 
// values of map 1and 2 
//when iterate thenre ios mumber  >1 so return true

// [] length will be zero then reeturn false
// input[1] return false