class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int length = intervals.length;
        List<int[]> resultList = new ArrayList<>();

        int pointer = 0;
        int insertPoint = length;
        while(pointer < length && insertPoint == length){
            int[] currInterval = intervals[pointer];
            int[] prevInterval = pointer == 0 ? null : intervals[pointer - 1];

            if(isOverlapping(currInterval, newInterval) || isBetween(newInterval, prevInterval, currInterval)){
                insertPoint = pointer;
            }else{
                resultList.add(currInterval);
                pointer++;
            }   
        }

        while(pointer < length && isOverlapping(newInterval, intervals[pointer])){
            newInterval[0] = Math.min(newInterval[0], intervals[pointer][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[pointer][1]);

            pointer++;
        }

        resultList.add(newInterval);

        while(pointer < length){
            resultList.add(intervals[pointer]);
            pointer++;
        }

        int[][] result = new int[resultList.size()][2];
        resultList.toArray(result);

        return result;

    }

    private boolean isOverlapping(int[] interval1, int[] interval2){
        return interval2[0] <= interval1[1];
    }

    private boolean isBetween(int[] newInterval, int[] prevInterval, int[] currInterval){
        if(prevInterval == null){
            return false;
        }
        return prevInterval[1] <= newInterval[0] && newInterval[1] <= currInterval[0];
    }
}
