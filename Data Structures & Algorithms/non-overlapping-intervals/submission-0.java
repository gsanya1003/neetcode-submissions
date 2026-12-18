class Pair{
    int a;
    int b;
    Pair(int a, int b){
        this.a=a;
        this.b=b;

    }

}
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        List<Pair > list = new ArrayList<>();
        for(int i = 0; i < n; i++){
           list.add(new Pair(intervals[i][0], intervals[i][1]));

        }
        int res = 0;
       list.sort((x, y) -> Integer.compare(x.a, y.a));
         int e = list.get(0).b;
         for(int i = 1; i < n; i++){
            Pair p = list.get(i);
            if(p.a >= e){
                e =p.b;
                continue;
            }
            else
            {
                res++;
                e = Math.min(e, p.b);
            }
         }
         return res;
    }
}
