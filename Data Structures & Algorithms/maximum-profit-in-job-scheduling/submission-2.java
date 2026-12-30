class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int length = startTime.length;
        int[][] jobs = new int[length][3];
        int[] dp = new int[length];

        for(int i = 0; i < length; i++){
            jobs[i] = new int[]{startTime[i], endTime[i], profit[i]};
            dp[i] = -1;
        }

        Arrays.sort(jobs, (a,b) -> Integer.compare(a[0], b[0]));

        return dfs(0, jobs, dp);
    }

    private int dfs(int position, int[][] jobs, int[] dp){
        if(position == jobs.length){
            return 0;
        }

        if(dp[position] != -1){
            return dp[position];
        }

        int nextPosition = jobs.length;

        int left = position + 1;
        int right = jobs.length - 1;
        
        while(left <= right){
            int middle = left + (right - left) / 2;

            if(jobs[position][1] <= jobs[middle][0]){
                nextPosition = middle;
                right = middle - 1;
            }else{
                left = middle + 1;
            }
        }

        int includeInterval = jobs[position][2] + dfs(nextPosition, jobs, dp);
        int excludeInterval = dfs(position + 1, jobs, dp);

        dp[position] = Math.max(includeInterval, excludeInterval);
        return dp[position];
    }
}