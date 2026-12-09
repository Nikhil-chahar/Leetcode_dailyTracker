class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ind = -1;
        long mx = Long.MAX_VALUE;
        int n = nums.length;

        long pre[] = new long[n];
        long suf[] = new long[n];
        
        pre[0] = nums[0];
        for(int i=1;i<n;i++){
            pre[i] = pre[i-1]+nums[i];
        }

        for(int i=n-2;i>=0;i--){
            suf[i] = suf[i+1]+nums[i+1];
        }

        // for(int i=0;i<n;i++){
        //     System.out.print(pre[i]+" ");
        // }
        // for(int i=0;i<n;i++){
        //     System.out.println(pre[i] +" "+suf[i]+" ");
        // }

        for(int i=0;i<n;i++){
            // int p = 0;
            // if(pre[i] != 0){
               long p = pre[i]/(i+1);
            // }
            long s = 0;
            if(i < n-1){
                s = suf[i]/(n-i-1);
            }

            long val = Math.abs(p - s);
            // System.out.println(p +" " + s+" " + val+" ");
            if(val < mx){
                mx = val;
                ind = i;
            }
        }

        return ind;
    }
}