class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long totalSum=0;
        for(int num:nums){
            totalSum+=num;
        }
        long leftSum=0;
        long minDiff=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            leftSum+=nums[i];
            int leftCnt=i+1;
            long leftAvg=leftSum/leftCnt;
            int rightCnt=n-i-1;
            long rightAvg=(rightCnt==0)?0:(totalSum-leftSum)/rightCnt;
            long diff=Math.abs(leftAvg-rightAvg);
            if(diff<minDiff){
                minDiff=diff;
                ans=i;
            }
        }
        return ans;
    }
}