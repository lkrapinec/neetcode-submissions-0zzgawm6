class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int length = startTime.length;
        int[][] jobs = new int[length][3];

        for(int i = 0; i < length; i++){
            jobs[i] = new int[]{startTime[i], endTime[i], profit[i]};
        }

        Arrays.sort(jobs, (a,b) -> Integer.compare(a[0], b[0]));

        return dfs(0, 0, jobs);
    }

    private int dfs(int position, int profit, int[][] jobs){
        if(position == jobs.length){
            return profit;
        }

        int nextPosition = jobs.length;
        for(int i = position + 1; i < jobs.length; i++){
            if(jobs[position][1] <= jobs[i][0]){
                nextPosition = i;
                break;
            }
        }

        int includeInterval = dfs(nextPosition, profit + jobs[position][2], jobs);
        int excludeInterval = dfs(position + 1, profit, jobs);

        return Math.max(includeInterval, excludeInterval);
    }
}