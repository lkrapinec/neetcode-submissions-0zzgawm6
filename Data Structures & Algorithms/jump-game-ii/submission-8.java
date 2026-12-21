class Solution {
    public int jump(int[] nums) {
        int result = 0;
        int left = 0;
        int right = 0;

        while(right < nums.length - 1){
            int maxJump = 0;
            for(int i = left; i <= right; i++){
                maxJump = Math.max(i + nums[i], maxJump);
            }

            left = right + 1;
            right = maxJump;
            result++;
        }

        return result;
    }
}
