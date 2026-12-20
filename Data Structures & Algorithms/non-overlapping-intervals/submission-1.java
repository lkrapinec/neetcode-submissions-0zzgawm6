class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        int result = 0;
        int end = Integer.MIN_VALUE;
        for(int[] interval : intervals){
            if(end > interval[0]){
                result++;
                end = Math.min(end, interval[1]);
            }else{
                end = interval[1];
            }
        }

        return result;
    }
}
