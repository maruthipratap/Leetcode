class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> indexMap=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            indexMap.put(nums[i],i);
        }
        for(int []op:operations){
            int old=op[0];
            int newVal=op[1];
            int idx=indexMap.get(old);
            nums[idx]=newVal;
            indexMap.remove(old);
            indexMap.put(newVal,idx);
        }
        return nums;
    }
}