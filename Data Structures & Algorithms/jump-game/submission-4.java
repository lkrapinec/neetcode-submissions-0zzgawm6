class Solution {
    public boolean canJump(int[] nums) {
        int maxJump = 0;

        for(int i = 0; i < nums.length - 1; i++){
            maxJump--;

            maxJump = Math.max(maxJump, nums[i]);
            if(maxJump <= 0){
                return false;
            }
        }

        return true;
    }
}
