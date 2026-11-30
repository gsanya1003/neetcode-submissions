


class Pair {
    int start;
    int end;

    Pair(int start, int end) {
        this.start = start;
        this.end = end;
    }
}

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.start, b.start)
        );

        int n = intervals.length;

        for (int i = 0; i < n; i++) {
            pq.add(new Pair(intervals[i][0], intervals[i][1]));
        }

        pq.add(new Pair(newInterval[0], newInterval[1]));

        ArrayList<int[]> list = new ArrayList<>();

        Pair first = pq.remove();

        int start = first.start;
        int end = first.end;

        while (!pq.isEmpty()) {

            Pair p = pq.remove();

            if (p.start <= end) {
                end = Math.max(end, p.end);
            } 
            else {
                list.add(new int[]{start, end});

                start = p.start;
                end = p.end;
            }
        }

        // Add the last merged interval
        list.add(new int[]{start, end});

        return list.toArray(new int[list.size()][]);
    }
}
