class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res=new ArrayList<>();
        int i=0;
        for( i=0;i<intervals.length;i++){
            int[] curr=intervals[i];
            if(newInterval==null || newInterval[0]>curr[1]){
                res.add(curr);
            }
            
            else if(newInterval[1]<curr[0]){
                res.add(newInterval);
                res.add(curr);
                newInterval=null;
            }
            else{
                newInterval[0]=Math.min(curr[0],newInterval[0]);
                newInterval[1]=Math.max(curr[1],newInterval[1]);
            }
        }

        if(newInterval!=null){res.add(newInterval);}
        return res.toArray(new int[res.size()][]);

        
    }
}
