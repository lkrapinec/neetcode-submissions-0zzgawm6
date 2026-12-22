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
        List<Integer> starts = new ArrayList<>();
        List<Integer> ends = new ArrayList<>();

        for(Interval interval : intervals){
            starts.add(interval.start);
            ends.add(interval.end);
        }

        Collections.sort(starts);
        Collections.sort(ends);

        int numOfRooms = 0;
        int maxNumberOfRooms = 0;

        int startIndex = 0;
        int endIndex = 0;

        int length = intervals.size();

        while(endIndex < length){
            if(startIndex < length && starts.get(startIndex) < ends.get(endIndex)){
                numOfRooms++;
                maxNumberOfRooms = Math.max(maxNumberOfRooms, numOfRooms);

                startIndex++;
            }else{
                numOfRooms--;

                endIndex++;
            }
        }

        return maxNumberOfRooms;
    }
}
