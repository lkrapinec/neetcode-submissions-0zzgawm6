class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        Map<Integer, List<Integer>> toIndex = new HashMap<>();
        int queryLength = queries.length;
        for(int i = 0; i < queryLength; i++){
            toIndex.computeIfAbsent(queries[i], (q) -> new ArrayList<>()).add(i);
        }
        Arrays.sort(queries);

        int[] result = new int[queryLength];

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        int intervalIndex = 0;
        
        for(int q : queries){
            while(intervalIndex < intervals.length && intervals[intervalIndex][0] <= q){
                int size = intervals[intervalIndex][1] - intervals[intervalIndex][0] + 1;
                minHeap.offer(new int[]{size, intervals[intervalIndex][1]});

                intervalIndex++;
            }

            while(!minHeap.isEmpty() && minHeap.peek()[1] < q){
                minHeap.poll();
            }

            int currResult = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
            for(int index : toIndex.get(q)){
                 result[index] = currResult;
            }

        }

        return result;
    }

    private boolean isInInterval(int target, int[] interval){
        return interval[0] <= target && interval[1] >= target;
    }
}
