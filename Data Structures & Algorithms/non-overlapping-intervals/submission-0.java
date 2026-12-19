class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        int biggestEndValue = Integer.MIN_VALUE;
        int result = 0;
        for(int[] interval : intervals){
            if(interval[0] >= biggestEndValue){
                biggestEndValue = interval[1];
                continue;
            }
            result++;
            biggestEndValue = Math.min(interval[1],biggestEndValue);
        }
        return result;
    }
}
