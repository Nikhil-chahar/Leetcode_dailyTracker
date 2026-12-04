class Solution {
    public int firstMatchingIndex(String s) {
        int lo =0;
        int hi = s.length()-1;
        while(lo <= hi){
            if(s.charAt(lo) == s.charAt(hi))
                return lo;
            lo++;
            hi--;
        }
        return -1;
    }
}