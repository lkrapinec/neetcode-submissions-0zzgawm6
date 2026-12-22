class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int length = queries.length;

        Map<Integer, List<Integer>> mapToIndexes = new HashMap<>();
        for(int i = 0; i < length; i++){
            mapToIndexes.computeIfAbsent(queries[i], (q) -> new ArrayList<>()).add(i);
        }

        Arrays.sort(queries);   
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));

        int intervalIndex = 0;

        int[] result = new int[length];

        for(int i = 0; i < length; i++){
            if(i > 0 && queries[i - 1] == queries[i]){
                continue;
            }

            int query = queries[i];
            while(intervalIndex < intervals.length && intervals[intervalIndex][0] <= query){
                int intervalStart = intervals[intervalIndex][0];
                int intervalEnd = intervals[intervalIndex][1];
                int size = intervalEnd - intervalStart + 1;
                minHeap.offer(new int[]{size, intervalEnd});

                intervalIndex++;
            }

            while(!minHeap.isEmpty() && minHeap.peek()[1] < query){
                minHeap.poll();
            }


            int minSize = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
            for(int index : mapToIndexes.get(query)){
                result[index] = minSize;
            }
        }

        return result;
    }
}
