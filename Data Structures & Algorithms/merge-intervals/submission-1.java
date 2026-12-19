class Solution {
    public int[][] merge(int[][] intervals) {
        int lenght = intervals.length;

        if (lenght == 0) {
            return new int[0][0];
        }

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> resultList = new ArrayList<>();
        for (int[] interval : intervals) {
            if (resultList.isEmpty()) {
                resultList.add(interval);
                continue;
            }

            int lastIndex = resultList.size() - 1;
            int[] lastInterval = resultList.get(lastIndex);
            if (lastInterval[1] >= interval[0]) {
                interval = new int[] {
                    Math.min(interval[0], lastInterval[0]), 
                    Math.max(interval[1], lastInterval[1])
                    };
                resultList.remove(lastIndex);
            }

            resultList.add(interval);
        }

        int[][] result = new int[resultList.size()][2];
        resultList.toArray(result);

        return result;
    }
}
