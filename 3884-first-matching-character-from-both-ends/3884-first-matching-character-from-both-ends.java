class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                ans=Math.min(ans,i);
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}