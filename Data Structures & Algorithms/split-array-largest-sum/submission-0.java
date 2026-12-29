class Solution {
    public int splitArray(int[] nums, int k) {
        int[][] dp = new int[nums.length + 1][k + 1];

        for (int i = 0; i <= nums.length; i++) {
            for (int j = 0; j <= k; j++) {
                if(i == nums.length && j == 0){
                    dp[i][j] = 0;
                }
                else if(i == nums.length || j == 0){
                    dp[i][j] = Integer.MAX_VALUE;
                }else{
                    dp[i][j] = -1;
                }
                
            }
        }

        return dfs(0, nums, k, dp);
    }

    private int dfs(int position, int[] nums, int k, int[][] dp) {
        //  if (position  == nums.length) {
        //     return k == 0 ? 0 : Integer.MAX_VALUE;
        // }
        // if (k == 0) {
        //     return Integer.MAX_VALUE;
        // }


        if (dp[position][k] != -1) {
            return dp[position][k];
        }

        int res = Integer.MAX_VALUE;

        int curSum = 0;
        for (int i = position; i <= nums.length - k; i++) {
            curSum += nums[i];

            res = Math.min(res, Math.max(curSum, dfs(i + 1, nums, k - 1, dp)));
        }

        dp[position][k] = res;

        return res;
    }
}