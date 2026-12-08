class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        Map<Integer,Integer> map=new HashMap<>();
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        int i=0;
        for(int q:Arrays.stream(queries).sorted().toArray()){
            while(i<intervals.length && intervals[i][0]<=q){
                int l=intervals[i][0];
                int r=intervals[i][1];
                int length=r-l+1;
                pq.add(new int[]{length,r});
                i++;
            }
            while(!pq.isEmpty() && pq.peek()[1]<q){
                pq.poll();
            }
           map.put(q,pq.isEmpty()?-1:pq.peek()[0]); 
        }
        int[] result=new int[queries.length];
        for(int j=0;j<queries.length;j++){
            result[j]=map.get(queries[j]);
        }
        return result;
    }
}
