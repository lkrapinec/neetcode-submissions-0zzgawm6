class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> resultList = new ArrayList<>();

        int[] prevInterval = null;
        for (int[] interval : intervals) {
            if (!resultList.isEmpty() && prevInterval[1] >= interval[0]) {
                prevInterval[1] = Math.max(prevInterval[1], interval[1]);
                prevInterval[0] = Math.min(prevInterval[0], interval[0]);
            } else {
                resultList.add(interval);
                prevInterval = interval;
            }

            
        }

        return resultList.toArray(new int[0][]);
    }
}
