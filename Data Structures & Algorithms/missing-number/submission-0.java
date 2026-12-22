class Solution {
    public int missingNumber(int[] nums) {
        int result = 0;
        for(int i = 0; i < nums.length + 1; i++){
            if(i != nums.length){
                result ^= nums[i];
            }
            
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