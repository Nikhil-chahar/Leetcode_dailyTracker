class Solution {
    public int digitFrequencyScore(int n) {
        int ar[]= new int[10];

        while(n > 0){
            int tem = n%10;
            ar[tem]++;
            n /=10;
        }
        int res = 0;
        for(int i=1;i<10;i++){
            res+= (i*ar[i]);
        }
        return res;
    }

}