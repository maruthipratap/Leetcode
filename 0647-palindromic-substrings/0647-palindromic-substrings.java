class Solution {
    public int countSubstrings(String s) {
        int cnt=0;
        int n=s.length();
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                String s1=s.substring(i,j+1);
                String s2=new StringBuilder(s1).reverse().toString();
                if(s1.equals(s2)){
                    cnt++;
                }
            }
        }
        return cnt;
    }
}