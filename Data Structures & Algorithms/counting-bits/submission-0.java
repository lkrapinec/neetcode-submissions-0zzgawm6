class Solution {
    public int[] countBits(int n) {
        int[] dp = new int[n + 1];

        dp[0] = 0;

        int jump = 1;
        for(int i = 1; i <= n; i++){
            if(i == jump * 2){
                jump = i;
            }

            dp[i] = 1 + dp[i - jump];
        } 

        return dp;
    }
}
