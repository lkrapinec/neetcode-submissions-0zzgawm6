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
        int size = intervals.size();
        List<Integer> starts = new ArrayList<>();
        List<Integer> ends = new ArrayList<>();

        for(Interval interval : intervals){
            starts.add(interval.start);
            ends.add(interval.end);
        }

        Collections.sort(starts);
        Collections.sort(ends);

        int result = 0;
        int count = 0;

        int startPointer = 0;
        int endPointer = 0;

        while(startPointer < size){
            if(endPointer < size && starts.get(startPointer) < ends.get(endPointer)){
                startPointer++;
                count++;
                result = Math.max(result, count);
            }else{
                count--;
                endPointer++;
            }
        }

        return result;
    }
}
