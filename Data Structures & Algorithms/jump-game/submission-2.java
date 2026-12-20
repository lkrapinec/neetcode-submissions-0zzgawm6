class Solution {
    public boolean canJump(int[] nums) {
        int length = nums.length;
        
        int maxJump = 0;

        for(int i = 0; i < length; i++){
            int curr = nums[maxJump] - (i - maxJump );
            if(curr < 0){
                return false;
            }


            if(curr < nums[i]){
                maxJump = i;
            }
        }

        return true;
    }
}
