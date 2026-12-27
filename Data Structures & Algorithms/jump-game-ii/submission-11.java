class Solution {
    public int jump(int[] nums) {
        int length = nums.length;
        int[] dp = new int[length];
        for(int i = 0; i < length; i++){
            dp[i] = 1000000;
        }
        dp[length - 1] = 0;

        for(int i = length - 2; i >= 0; i--){
           int end = Math.min(length - 1, i + nums[i]);
           for(int j = i + 1; j <= end; j++){
                dp[i] = Math.min(dp[i], dp[j] + 1);
           }
        }

        return dp[0];
    }
}
