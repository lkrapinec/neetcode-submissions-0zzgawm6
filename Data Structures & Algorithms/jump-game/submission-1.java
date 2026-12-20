class Solution {
    public boolean canJump(int[] nums) {
        int length = nums.length;
        boolean[] canVisit = new boolean[length];
        canVisit[0] = true;

        for(int i = 0; i < length; i++){
            if(canVisit[i]){
                int borded = Math.min(nums[i], length - i - 1);
                for(int j = 1; j <= borded; j++){
                    canVisit[i + j] = true;
                }
            }
        }

        return canVisit[length - 1];
    }
}
