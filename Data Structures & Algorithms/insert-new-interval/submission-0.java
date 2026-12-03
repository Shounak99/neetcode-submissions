class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> listIntervals=new ArrayList<>();
        for(int[] interval:intervals){
            listIntervals.add(interval);
        }
        int idx=0;
        for(idx=0;idx<listIntervals.size();idx++){
            if(newInterval[0]<=listIntervals.get(idx)[0]){
                break;
            }
        }
        listIntervals.add(idx,newInterval);
        List<int[]> finalList=new ArrayList<>();
        finalList.add(listIntervals.get(0));
        for(int i=1;i<listIntervals.size();i++){
            int[] prev=finalList.get(finalList.size()-1);
            int[] next=listIntervals.get(i);
            if(prev[1]>=next[0]){
                prev[1]=Math.max(prev[1],next[1]);
            }
            else{
                finalList.add(next);
            }
        }
        int[][] result=new int[finalList.size()][2];
        for(int i=0;i<finalList.size();i++){
            result[i]=finalList.get(i);
        }
        return result;
    }
   
}
