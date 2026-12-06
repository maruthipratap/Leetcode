class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        ArrayList<int[]> list=new ArrayList<>();
        int n=intervals.length;
        list.add(intervals[0]);
        for(int i=1;i<n;i++){
            int[] last=list.get(list.size()-1);
            int[] crnt=intervals[i];
            if(last[1]>=crnt[0]){
                last[1]=Math.max(last[1],crnt[1]);
            }else{
                list.add(crnt);
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}