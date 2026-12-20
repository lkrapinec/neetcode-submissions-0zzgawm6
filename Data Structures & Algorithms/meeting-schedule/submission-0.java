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
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, (a,b) -> Integer.compare(a.start,b.start));

        Interval prev = null;
        for(Interval interval : intervals){
            if(prev == null){
                prev = interval;
                continue;
            }

            boolean isConflict = interval.start < prev.end;
            if(isConflict){
                return false;
            }

            prev = interval;
        }

        return true;
    }
}