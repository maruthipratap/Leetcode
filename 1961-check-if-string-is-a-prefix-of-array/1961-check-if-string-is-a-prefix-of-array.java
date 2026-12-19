class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        int targetLen=s.length();
        for(String w:words){
            sb.append(w);
            if(sb.length()==targetLen){
                return sb.toString().equals(s);
            }
            if(sb.length()>targetLen){
                return false;
            }
        }
        return false;
    }
}