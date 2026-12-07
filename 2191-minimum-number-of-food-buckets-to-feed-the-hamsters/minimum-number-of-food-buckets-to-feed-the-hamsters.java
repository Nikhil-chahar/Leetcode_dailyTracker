class Solution {
    public int minimumBuckets(String ham) {
        int n = ham.length();
        int c =0;

        for(int i=0;i<n;i++){
            if(ham.charAt(i) == 'H'){

                if(i+2 < n && ham.charAt(i+2) == 'H' && ham.charAt(i+1) == '.'){
                    c++;
                    i+=2;
                }
                else if(i-1 >=0 && ham.charAt(i-1) == '.'){
                    c++;
                }else if(i+1 < n && ham.charAt(i) == 'H' && ham.charAt(i+1) == '.'){
                    c++;
                }else{
                    return -1;
                }
            }
        }
        return c;
    }
}