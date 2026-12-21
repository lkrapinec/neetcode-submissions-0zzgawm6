class Solution {
    public int jump(int[] nums) {
        int length = nums.length;
        int[] numOfJumps = new int[length];

        numOfJumps[length - 1] = 0;

        for(int i = length - 2; i >= 0; i--){
            int maxJump = Math.min(nums[i], length - i - 1);

            numOfJumps[i] = numOfJumps[i + 1] + 1;
            for(int j = 2; j <= maxJump; j++){
                numOfJumps[i] = Math.min(numOfJumps[i], numOfJumps[j + i] + 1);
            }
        }

        return numOfJumps[0];
    }
}
