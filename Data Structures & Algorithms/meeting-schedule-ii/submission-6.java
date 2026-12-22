/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        Collections.sort(intervals, (a,b) -> Integer.compare(a.start, b.start));
        
        int result = 0;

        for(Interval interval : intervals){
            if(!minHeap.isEmpty() && minHeap.peek() <= interval.start){
                minHeap.poll();
            }

            minHeap.offer(interval.end);
            result = Math.max(result, minHeap.size());
        }

        return result;
    }
}
