class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int length = intervals.length;
        List<int[]> resultList = new ArrayList<>();

        int pointer = 0;

        while(pointer < length && intervals[pointer][1] < newInterval[0]){
            resultList.add(intervals[pointer]);

            pointer++;
        }

        while(pointer < length && intervals[pointer][0] <= newInterval[1]){
            newInterval[0] = Math.min(newInterval[0], intervals[pointer][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[pointer][1]);

            pointer++;
        }

        resultList.add(newInterval);

        while(pointer < length){
            resultList.add(intervals[pointer]);
            pointer++;
        }

        return resultList.toArray(new int[0][]);

    }

}
