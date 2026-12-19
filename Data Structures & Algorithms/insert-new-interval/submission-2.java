class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int length = intervals.length;

        if(length == 0){
            return new int[][]{newInterval};
        }


        int left = 0;
        int right = length -1;

        int positionToInsert = length;

        while(left <= right){
            int mid = left + (right - left) / 2;

            int[] interval = intervals[mid];
            if(interval[1] >= newInterval[0]){
                positionToInsert = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }

        List<int[]> resultList = new ArrayList<>();

        for(int i = 0; i < positionToInsert; i++){
            resultList.add(intervals[i]);
        }

        
        int[] mergedInterval = newInterval;


        while(positionToInsert < length && canMerge(intervals[positionToInsert], mergedInterval)){
            mergedInterval = merge(intervals[positionToInsert], mergedInterval);
            positionToInsert++;
        }

        resultList.add(mergedInterval);

        for(int i = positionToInsert; i < length; i++){
            resultList.add(intervals[i]);
        }
        
        int[][] result = new int[resultList.size()][2];
        resultList.toArray(result);

        return result;
    }

    private boolean canMerge(int[] interval1, int[] interval2){
        if(interval1[0] > interval2[0]){
            return canMerge(interval2, interval1);
        }
        return interval1[1] >= interval2[0];
    }

    private int[] merge(int[] interval1, int[] interval2){
        return new int[]{Math.min(interval1[0], interval2[0]), Math.max(interval1[1], interval2[1])};
    }
}
