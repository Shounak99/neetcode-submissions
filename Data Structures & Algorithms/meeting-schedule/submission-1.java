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
        if(intervals.size()==0){
            return true;
        }
        Collections.sort(intervals,(a,b)->a.end-b.end==0?a.start-b.start:a.end-b.end);
        List<Interval> result=new ArrayList<>();
        result.add(intervals.get(0));
        for(int i=1;i<intervals.size();i++){
            Interval prev=result.get(result.size()-1);
            Interval curr=intervals.get(i);
            if(prev.end<=curr.start){
                prev.start=Math.min(prev.start,curr.start);
                prev.end=Math.max(prev.end,curr.end);
            }
            else{
                result.add(curr);
            }
        }
        return result.size()==1;
    }
}
