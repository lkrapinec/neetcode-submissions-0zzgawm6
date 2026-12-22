class Solution {
    public int maxSubArray(int[] nums) {
        int length = nums.length;
        int[][] dp = new int[length + 1][2];

        dp[length - 1][0] = nums[length - 1];
        dp[length - 1][1] = nums[length - 1];

        for(int i = length - 2; i >= 0; i--){
            dp[i][1] = Math.max(nums[i], nums[i] + dp[i + 1][1]);
            dp[i][0] = Math.max(dp[i][1], dp[i + 1][0]);
        }

        return dp[0][0];
    }
}
