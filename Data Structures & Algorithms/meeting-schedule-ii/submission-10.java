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
        if (intervals == null || intervals.isEmpty()) return 0;
      PriorityQueue<Interval> pq = new PriorityQueue<>((a,b)->(a.end-b.end));
      intervals.sort((a,b)->Integer.compare(a.start,b.start));
      pq.add(intervals.get(0));
      int n = intervals.size();
      int size = 0;
      for(int i = 1; i < n; i++){
        Interval p = intervals.get(i);
        if(!pq.isEmpty() && pq.peek().end <= p.start){
           while(!pq.isEmpty() && pq.peek().end <= p.start){
            pq.remove();
           }
        }
           pq.add(p);
           size = Math.max(size, pq.size());
        
      }
     size = Math.max(size, pq.size());
     return size;
    }
}
