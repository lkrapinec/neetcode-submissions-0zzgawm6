class Solution {
    public int[] countBits(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 0;
        // dp[1] = 1;

        int digit = 1;
        for(int i = 1; i <= n; i++){
            if(digit * 2 == i){
                digit = i;
            }

            dp[i] = dp[i - digit] + 1;
        }

        return dp;
    }
}


