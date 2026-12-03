class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[1]-b[1]==0?a[0]-b[0]:a[1]-b[1]);
        List<int[]> res=new ArrayList<>();
        res.add(intervals[0]);
        int count=0;
        for(int i=1;i<intervals.length;i++){
            int[] prev=res.get(res.size()-1);
            int[] curr=intervals[i];
            if(prev[1]<=curr[0]){
                res.add(curr);
            }
            else{
                count++;
            }
        }
        return count;
    }
}
