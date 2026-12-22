class Solution {
    public int missingNumber(int[] nums) {
        int result = nums.length;
        for(int i = 0; i < nums.length; i++){
            result ^= nums[i];
            result ^= i;
        }

        return result;
    }
}

//00
//01
//10
//11

//1
//0
//1