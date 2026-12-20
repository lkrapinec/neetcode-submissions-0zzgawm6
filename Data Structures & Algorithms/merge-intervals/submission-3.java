class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> resultList = new ArrayList<>();

        for (int[] interval : intervals) {
            if (!resultList.isEmpty() && resultList.get(resultList.size() - 1)[1] >= interval[0]) {
                resultList.get(resultList.size() - 1)[1] =
                    Math.max(resultList.get(resultList.size() - 1)[1], interval[1]);
                resultList.get(resultList.size() - 1)[0] =
                    Math.min(resultList.get(resultList.size() - 1)[0], interval[0]);
            } else {
                resultList.add(interval);
            }
        }

        return resultList.toArray(new int[0][]);
    }
}
